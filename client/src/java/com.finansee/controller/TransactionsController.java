package com.finansee.controller;

import com.finansee.model.Transaction;
import com.finansee.model.DashboardData;
import com.finansee.view.TransactionsPanel;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import javax.swing.SwingWorker;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.time.format.DateTimeFormatter;

public class TransactionsController {
    private TransactionsPanel view;
    private final ObjectMapper mapper;
    private static final String BASE_URL = "http://localhost:8080/api/";

    public TransactionsController(TransactionsPanel view) {
        this.view = view;
        mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
    }

    public void loadAllData() {
        new SwingWorker<Map<String, List<Transaction>>, Void>() {
            @Override
            protected Map<String, List<Transaction>> doInBackground() throws Exception {
                // INTEGRASI DI SINI: Fetch Summary dan All Transactions

                // 1. Fetch All Transactions
                String transJson = fetchApiData(BASE_URL + "transactions");
                CollectionType listType = mapper.getTypeFactory().constructCollectionType(List.class, Transaction.class);
                List<Transaction> transactions = mapper.readValue(transJson, listType);

                // 2. Group by Month (Key untuk Map)
                DateTimeFormatter monthFormatter = DateTimeFormatter.ofPattern("MMMM yyyy");

                return transactions.stream()
                        .collect(Collectors.groupingBy(
                                t -> t.getCreatedAt().format(monthFormatter)
                        ));
            }

            // Helper method untuk fetch data dari API
            private String fetchApiData(String urlString) throws Exception {
                URL url = new URL(urlString);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");
                conn.setRequestProperty("Accept", "application/json");

                if (conn.getResponseCode() != 200) {
                    throw new RuntimeException("API Gagal (Code: " + conn.getResponseCode() + ") at " + urlString);
                }

                BufferedReader br = new BufferedReader(new InputStreamReader((conn.getInputStream())));
                StringBuilder sb = new StringBuilder();
                String output;
                while ((output = br.readLine()) != null) { sb.append(output); }
                conn.disconnect();
                return sb.toString();
            }

            @Override
            protected void done() {
                try {
                    Map<String, List<Transaction>> groupedTransactions = get();
                    // Kita asumsikan DashboardData (Summary) akan di-fetch secara terpisah di View
                    view.updateTransactionList(groupedTransactions);
                } catch (Exception e) {
                    e.printStackTrace();
                    view.showError("Gagal memuat transaksi: " + e.getMessage());
                }
            }
        }.execute();
    }
}
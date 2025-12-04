package com.finansee.controller;

import com.finansee.model.Transaction;
import com.finansee.view.TransactionsPanel;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import javax.swing.SwingWorker;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.SimpleDateFormat; // FIX: Import ini
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TransactionsController {
    private TransactionsPanel view;
    private final ObjectMapper mapper;

    // Pastikan ID ini sesuai dengan database Anda (dari data.sql MSSQL)
    private static final String ACCOUNT_ID = "3C905599-8137-47D8-BD98-752119106096";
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
                // Fetch Transaction dengan parameter accountId
                String url = BASE_URL + "transactions?accountId=" + ACCOUNT_ID;

                String transJson = fetchApiData(url);
                CollectionType listType = mapper.getTypeFactory().constructCollectionType(List.class, Transaction.class);
                List<Transaction> transactions = mapper.readValue(transJson, listType);

                // FIX: Gunakan SimpleDateFormat untuk java.util.Date
                SimpleDateFormat monthFormatter = new SimpleDateFormat("MMMM yyyy");

                return transactions.stream()
                        .collect(Collectors.groupingBy(
                                t -> {
                                    // Handle null date safety
                                    if (t.getDate() == null) return "Unknown Date";
                                    return monthFormatter.format(t.getDate());
                                }
                        ));
            }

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
                    view.updateTransactionList(groupedTransactions);
                } catch (Exception e) {
                    e.printStackTrace();
                    view.showError("Gagal memuat transaksi: " + e.getMessage());
                }
            }
        }.execute();
    }
}
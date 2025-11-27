package com.finansee.controller;

import com.finansee.model.*;
import com.finansee.view.DashboardPanel;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import javax.swing.SwingWorker;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Collections;
import java.util.List;

public class DashboardViewController {
    private DashboardPanel view;
    private final ObjectMapper mapper; // Untuk konversi JSON

    public DashboardViewController(DashboardPanel view) {
        this.view = view;
        // Inisialisasi Jackson ObjectMapper dan register modul Java 8 Date/Time
        mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
    }

    public void loadDashboardData() {
        new SwingWorker<DashboardData, Void>() {
            @Override
            protected DashboardData doInBackground() throws Exception {
                // INTEGRASI DI SINI
                String apiUrl = "http://localhost:8080/api/dashboard/summary";

                try {
                    URL url = new URL(apiUrl);
                    HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                    conn.setRequestMethod("GET");
                    conn.setRequestProperty("Accept", "application/json");

                    if (conn.getResponseCode() != 200) {
                        // Jika koneksi gagal, throw exception
                        throw new RuntimeException("HTTP GET Failed : " + conn.getResponseCode());
                    }

                    BufferedReader br = new BufferedReader(new InputStreamReader((conn.getInputStream())));
                    StringBuilder sb = new StringBuilder();
                    String output;
                    while ((output = br.readLine()) != null) {
                        sb.append(output);
                    }
                    conn.disconnect();

                    // Map JSON response ke Client DTO (DashboardData)
                    DashboardData data = mapper.readValue(sb.toString(), DashboardData.class);

                    // Karena Backend menggunakan BigDecimal dan Client DTO menggunakan Double,
                    // Kita perlu memastikan konversi berjalan baik (sudah dihandle Jackson, tapi perlu dicek).

                    return data;

                } catch (Exception e) {
                    // Jika Backend mati, kembalikan data kosong atau dummy error
                    System.err.println("Error fetching data from API: " + e.getMessage());
                    return createDummyDataOnError();
                }
            }

            @Override
            protected void done() {
                try {
                    DashboardData data = get();
                    view.updateView(data);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }.execute();
    }

    // Fallback jika API gagal
    private DashboardData createDummyDataOnError() {
        DashboardData data = new DashboardData();
        data.setUserName("OFFLINE");
        data.setTotalBalance(0.0);
        data.setTotalIncome(0.0);
        data.setTotalExpense(0.0);
        data.setRecentTransactions(Collections.emptyList());
        return data;
    }
}
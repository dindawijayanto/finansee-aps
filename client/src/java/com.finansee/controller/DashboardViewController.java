package com.finansee.controller;

import com.finansee.model.DashboardData;
import com.finansee.view.DashboardPanel;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import javax.swing.SwingWorker;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Collections;

public class DashboardViewController {
    private DashboardPanel view;
    private final ObjectMapper mapper;

    // GANTI ID INI DENGAN ID AKUN DARI DATABASE ANDA
    private static final String ACCOUNT_ID = "3C905599-8137-47D8-BD98-752119106096";
    private static final String API_URL = "http://localhost:8080/api/dashboard/summary?accountId=" + ACCOUNT_ID;

    public DashboardViewController(DashboardPanel view) {
        this.view = view;
        mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
    }

    public void loadDashboardData() {
        new SwingWorker<DashboardData, Void>() {
            @Override
            protected DashboardData doInBackground() throws Exception {
                try {
                    URL url = new URL(API_URL);
                    HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                    conn.setRequestMethod("GET");
                    conn.setRequestProperty("Accept", "application/json");

                    if (conn.getResponseCode() != 200) {
                        throw new RuntimeException("HTTP GET Failed : " + conn.getResponseCode());
                    }

                    BufferedReader br = new BufferedReader(new InputStreamReader((conn.getInputStream())));
                    StringBuilder sb = new StringBuilder();
                    String output;
                    while ((output = br.readLine()) != null) {
                        sb.append(output);
                    }
                    conn.disconnect();

                    return mapper.readValue(sb.toString(), DashboardData.class);

                } catch (Exception e) {
                    System.err.println("Error fetching dashboard data: " + e.getMessage());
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
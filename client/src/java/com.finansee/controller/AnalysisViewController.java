package com.finansee.controller;

import com.finansee.model.PeriodSummary; // Gunakan model baru
import com.finansee.view.AnalysisPanel;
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

public class AnalysisViewController {
    private AnalysisPanel view;
    private final ObjectMapper mapper;

    // ID AKUN DUMMY (Pastikan sama dengan sebelumnya)
    private static final String ACCOUNT_ID = "3C905599-8137-47D8-BD98-752119106096";

    // URL Dasar (tanpa parameter type)
    private static final String BASE_URL = "http://localhost:8080/api/analysis?accountId=" + ACCOUNT_ID;

    public AnalysisViewController(AnalysisPanel view) {
        this.view = view;
        mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
    }

    // Method sekarang menerima parameter type
    public void loadAndRenderChart(String periodType) {
        new SwingWorker<List<PeriodSummary>, Void>() {
            @Override
            protected List<PeriodSummary> doInBackground() throws Exception {
                try {
                    // Tambahkan parameter type ke URL: &type=WEEKLY
                    String urlStr = BASE_URL + "&type=" + periodType;

                    URL url = new URL(urlStr);
                    HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                    conn.setRequestMethod("GET");
                    conn.setRequestProperty("Accept", "application/json");

                    if (conn.getResponseCode() != 200) {
                        throw new RuntimeException("API Gagal: " + conn.getResponseCode());
                    }

                    BufferedReader br = new BufferedReader(new InputStreamReader((conn.getInputStream())));

                    // Gunakan Model PeriodSummary
                    CollectionType listType = mapper.getTypeFactory().constructCollectionType(List.class, PeriodSummary.class);
                    List<PeriodSummary> data = mapper.readValue(br, listType);

                    conn.disconnect();
                    return data;

                } catch (Exception e) {
                    System.err.println("Error fetching analysis: " + e.getMessage());
                    return Collections.emptyList();
                }
            }

            @Override
            protected void done() {
                try {
                    List<PeriodSummary> data = get();
                    // Pastikan method renderChart di view menerima List<PeriodSummary>
                    view.renderChart(data);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }.execute();
    }
}
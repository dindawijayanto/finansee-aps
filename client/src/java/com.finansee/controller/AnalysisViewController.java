package com.finansee.controller;

import com.finansee.model.DailySummary;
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
    private static final String API_URL = "http://localhost:8080/api/analysis/daily";

    public AnalysisViewController(AnalysisPanel view) {
        this.view = view;
        mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule()); // Penting untuk LocalDate
    }

    public void loadAndRenderChart() {
        new SwingWorker<List<DailySummary>, Void>() {
            @Override
            protected List<DailySummary> doInBackground() throws Exception {
                // INTEGRASI DI SINI
                try {
                    URL url = new URL(API_URL);
                    HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                    conn.setRequestMethod("GET");
                    conn.setRequestProperty("Accept", "application/json");

                    if (conn.getResponseCode() != 200) {
                        throw new RuntimeException("API Analysis Gagal (Code: " + conn.getResponseCode() + ")");
                    }

                    BufferedReader br = new BufferedReader(new InputStreamReader((conn.getInputStream())));
                    CollectionType listType = mapper.getTypeFactory().constructCollectionType(List.class, DailySummary.class);
                    List<DailySummary> data = mapper.readValue(br, listType);
                    conn.disconnect();
                    return data;

                } catch (Exception e) {
                    System.err.println("Error fetching analysis data: " + e.getMessage());
                    return Collections.emptyList();
                }
            }

            @Override
            protected void done() {
                try {
                    List<DailySummary> data = get();
                    view.renderChart(data);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }.execute();
    }
}
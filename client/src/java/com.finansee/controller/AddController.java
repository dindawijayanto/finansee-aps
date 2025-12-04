package com.finansee.controller;

import com.finansee.model.Category;
import com.finansee.dto.TransactionRequestDTO;
import com.finansee.dto.GoalRequestDTO;
import com.finansee.view.dialog.AddGoalDialog;
import com.finansee.view.dialog.AddTransactionDialog;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import javax.swing.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.math.BigDecimal;

public class AddController {
    private final ObjectMapper mapper;

    // GANTI ID INI DENGAN ID AKUN DARI DATABASE ANDA
    private static final String ACCOUNT_ID = "3C905599-8137-47D8-BD98-752119106096";

    private static final String BASE_URL = "http://localhost:8080/api/";
    private static final String APPLICATION_JSON = "application/json";

    public AddController() {
        mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
    }

    public List<Category> getCategories(String type) {
        try {
            // URL: /api/categories?type=EXPENSE&accountId=...
            String urlStr = BASE_URL + "categories?type=" + type.toUpperCase() + "&accountId=" + ACCOUNT_ID;
            URL url = new URL(urlStr);

            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Accept", APPLICATION_JSON);

            if (conn.getResponseCode() != 200) {
                System.err.println("Failed to fetch categories. Code: " + conn.getResponseCode());
                return Collections.emptyList();
            }

            BufferedReader br = new BufferedReader(new InputStreamReader((conn.getInputStream())));
            CollectionType listType = mapper.getTypeFactory().constructCollectionType(List.class, Category.class);
            List<Category> categories = mapper.readValue(br, listType);
            conn.disconnect();
            return categories;

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Gagal mengambil data kategori: " + e.getMessage(), "Error API", JOptionPane.ERROR_MESSAGE);
            return Collections.emptyList();
        }
    }

    public boolean submitTransaction(AddTransactionDialog dialog, String type) {
        try {
            // 1. Validasi
            String title = dialog.getSubmittedTitle();
            String amountStr = dialog.getSubmittedAmount();
            Category category = dialog.getSelectedCategory();
            String note = dialog.getSubmittedNote();

            if (title.isBlank() || amountStr.isBlank() || category == null) {
                throw new IllegalArgumentException("Judul, Jumlah, dan Kategori harus diisi.");
            }

            BigDecimal amount = new BigDecimal(amountStr);
            UUID categoryId = UUID.fromString(category.getId());

            TransactionRequestDTO requestDTO = new TransactionRequestDTO();
            requestDTO.setTitle(title);
            requestDTO.setAmount(amount);
            requestDTO.setType(type.toUpperCase());
            requestDTO.setCategoryId(categoryId);
            requestDTO.setNote(note);

            // 2. Kirim ke Backend (Dengan Parameter accountId)
            URL url = new URL(BASE_URL + "transactions?accountId=" + ACCOUNT_ID);

            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", APPLICATION_JSON);
            conn.setDoOutput(true);

            String jsonInputString = mapper.writeValueAsString(requestDTO);
            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = jsonInputString.getBytes("utf-8");
                os.write(input, 0, input.length);
            }

            if (conn.getResponseCode() != 200 && conn.getResponseCode() != 201) {
                throw new RuntimeException("Gagal: " + conn.getResponseCode());
            }

            conn.disconnect();
            JOptionPane.showMessageDialog(dialog, type + " berhasil ditambahkan!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(dialog, "Gagal: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public boolean submitGoal(AddGoalDialog dialog) {
        try {
            String title = dialog.getSubmittedTitle();
            BigDecimal targetAmount = dialog.getSubmittedTargetAmount();
            BigDecimal savedAmount = dialog.getSubmittedSavedAmount();
            Date deadline = dialog.getSubmittedDeadline();

            if (title.isBlank() || targetAmount == null || savedAmount == null || deadline == null) {
                throw new IllegalArgumentException("Semua field wajib diisi.");
            }

            GoalRequestDTO requestDTO = new GoalRequestDTO();
            requestDTO.setTitle(title);
            requestDTO.setTargetAmount(targetAmount);
            requestDTO.setSavedAmount(savedAmount);
            requestDTO.setDeadline(deadline);

            // POST ke Backend (Dengan Parameter accountId)
            URL url = new URL(BASE_URL + "goals?accountId=" + ACCOUNT_ID);

            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", APPLICATION_JSON);
            conn.setDoOutput(true);

            String jsonInputString = mapper.writeValueAsString(requestDTO);
            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = jsonInputString.getBytes("utf-8");
                os.write(input, 0, input.length);
            }

            if (conn.getResponseCode() != 200 && conn.getResponseCode() != 201) {
                throw new RuntimeException("Gagal: " + conn.getResponseCode());
            }

            conn.disconnect();
            JOptionPane.showMessageDialog(dialog, "Target Tabungan berhasil ditambahkan!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(dialog, "Gagal: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }
}
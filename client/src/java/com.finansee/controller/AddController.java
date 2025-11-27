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
    private static final String BASE_URL = "http://localhost:8080/api/";
    private static final String APPLICATION_JSON = "application/json";

    public AddController() {
        mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
    }

    public List<Category> getCategories(String type) {
        // INTEGRASI DI SINI: Panggil Backend untuk mengambil kategori berdasarkan tipe
        try {
            URL url = new URL(BASE_URL + "categories?type=" + type.toUpperCase());
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Accept", APPLICATION_JSON);

            if (conn.getResponseCode() != 200) {
                System.err.println("Failed to fetch categories. Response code: " + conn.getResponseCode());
                // Handle case where categories endpoint might be down but dashboard still needs to load
                return Collections.emptyList();
            }

            BufferedReader br = new BufferedReader(new InputStreamReader((conn.getInputStream())));

            // Konfigurasi Jackson untuk List<Category>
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
        // INTEGRASI DI SINI: Panggil Backend untuk POST Expense/Income
        try {
            // --- 1. VALIDASI & PEMBENTUKAN DTO ---
            String title = dialog.getSubmittedTitle();
            String amountStr = dialog.getSubmittedAmount();
            Category category = dialog.getSelectedCategory();
            String note = dialog.getSubmittedNote();

            if (title.isBlank() || amountStr.isBlank() || category == null) {
                throw new IllegalArgumentException("Judul, Jumlah, dan Kategori harus diisi.");
            }

            // Konversi Amount string ke BigDecimal
            BigDecimal amount = new BigDecimal(amountStr);
            UUID categoryId = UUID.fromString(category.getId());

            TransactionRequestDTO requestDTO = new TransactionRequestDTO();
            requestDTO.setTitle(title);
            requestDTO.setAmount(amount);
            requestDTO.setType(type.toUpperCase());
            requestDTO.setCategoryId(categoryId);
            requestDTO.setNote(note);

            // --- 2. KIRIM POST REQUEST ---
            URL url = new URL(BASE_URL + "transactions");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", APPLICATION_JSON);
            conn.setDoOutput(true);

            // Tulis JSON ke Body Request
            String jsonInputString = mapper.writeValueAsString(requestDTO);
            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = jsonInputString.getBytes("utf-8");
                os.write(input, 0, input.length);
            }

            if (conn.getResponseCode() != HttpURLConnection.HTTP_OK && conn.getResponseCode() != HttpURLConnection.HTTP_CREATED) {
                // Ambil error response dari server jika gagal
                String errorResponse = new BufferedReader(new InputStreamReader(conn.getErrorStream())).readLine();
                throw new RuntimeException("Gagal (Code: " + conn.getResponseCode() + "): " + errorResponse);
            }

            conn.disconnect();
            JOptionPane.showMessageDialog(dialog, type + " berhasil ditambahkan!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            return true;

        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(dialog, "Input tidak valid: " + e.getMessage(), "Error Validasi", JOptionPane.ERROR_MESSAGE);
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(dialog, "Gagal menambahkan " + type + ": " + e.getMessage(), "Error API", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public boolean submitGoal(AddGoalDialog dialog) {
        // INTEGRASI DI SINI: Panggil Backend untuk POST Goal
        try {
            // --- 1. VALIDASI & PEMBENTUKAN DTO ---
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

            // --- 2. KIRIM POST REQUEST ---
            URL url = new URL(BASE_URL + "goals");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", APPLICATION_JSON);
            conn.setDoOutput(true);

            // Tulis JSON ke Body Request
            String jsonInputString = mapper.writeValueAsString(requestDTO);
            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = jsonInputString.getBytes("utf-8");
                os.write(input, 0, input.length);
            }

            if (conn.getResponseCode() != HttpURLConnection.HTTP_OK && conn.getResponseCode() != HttpURLConnection.HTTP_CREATED) {
                // Ambil error response dari server jika gagal
                String errorResponse = new BufferedReader(new InputStreamReader(conn.getErrorStream())).readLine();
                throw new RuntimeException("Gagal (Code: " + conn.getResponseCode() + "): " + errorResponse);
            }

            conn.disconnect();

            JOptionPane.showMessageDialog(dialog, "Target Tabungan berhasil ditambahkan!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            return true;

        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(dialog, "Input tidak valid: " + e.getMessage(), "Error Validasi", JOptionPane.ERROR_MESSAGE);
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(dialog, "Gagal menambahkan Target Tabungan: " + e.getMessage(), "Error API", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }
}
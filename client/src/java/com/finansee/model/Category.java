package com.finansee.model;

// Client DTO untuk menerima list kategori dari Backend
public class Category {
    private String id; // Kita gunakan String untuk memudahkan parsing UUID dari JSON
    private String name;
    private String type;
    private String iconUrl;

    // --- Constructor Kosong (Wajib untuk Jackson) ---
    public Category() {}

    // --- Getters and Setters ---
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getIconUrl() {
        return iconUrl;
    }

    public void setIconUrl(String iconUrl) {
        this.iconUrl = iconUrl;
    }
}
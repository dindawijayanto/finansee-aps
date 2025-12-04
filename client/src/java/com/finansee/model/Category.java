package com.finansee.model;

public class Category {
    private String id;
    private String name;
    private String type;
    private String iconUrl;

    public Category() {}

    // Constructor manual untuk testing UI
    public Category(String name, String type) {
        this.name = name;
        this.type = type;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getIconUrl() { return iconUrl; }
    public void setIconUrl(String iconUrl) { this.iconUrl = iconUrl; }

    @Override
    public String toString() {
        return name; // Agar di ComboBox muncul namanya saja
    }
}
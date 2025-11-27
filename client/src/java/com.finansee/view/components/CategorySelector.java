package com.finansee.view.components;

import com.finansee.model.Category;
import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Vector;

// Komponen Dropdown untuk memilih kategori
public class CategorySelector extends JComboBox<String> {
    private List<Category> availableCategories;
    private DefaultComboBoxModel<String> model;

    public CategorySelector() {
        model = new DefaultComboBoxModel<>();
        setModel(model);
        setPreferredSize(new Dimension(150, 25));
    }

    public void setCategories(List<Category> categories) {
        this.availableCategories = categories;
        model.removeAllElements();

        if (categories == null || categories.isEmpty()) {
            model.addElement("Loading categories...");
            setEnabled(false);
            return;
        }

        for (Category cat : categories) {
            model.addElement(cat.getName());
        }
        setEnabled(true);
    }

    public Category getSelectedCategory() {
        int index = getSelectedIndex();
        if (index >= 0 && availableCategories != null && index < availableCategories.size()) {
            return availableCategories.get(index);
        }
        return null;
    }
}
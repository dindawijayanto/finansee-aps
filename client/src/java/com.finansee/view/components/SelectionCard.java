package com.finansee.view.components;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class SelectionCard extends JButton {
    public SelectionCard(String title, String subtitle, Color color) {
        // Style dasar
        setLayout(new BorderLayout(20, 0));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(color.brighter(), 2),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Icon Samping
        JLabel icon = new JLabel(">", SwingConstants.CENTER); // Placeholder icon
        icon.setFont(new Font("SansSerif", Font.BOLD, 24));
        icon.setForeground(color.darker());
        add(icon, BorderLayout.EAST);

        // Text Content
        JPanel textPanel = new JPanel(new GridLayout(2, 1));
        textPanel.setBackground(Color.WHITE);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        titleLabel.setForeground(color.darker());

        JLabel subtitleLabel = new JLabel(subtitle);
        subtitleLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        subtitleLabel.setForeground(Color.GRAY);

        textPanel.add(titleLabel);
        textPanel.add(subtitleLabel);

        add(textPanel, BorderLayout.CENTER);
    }

    // Method agar mudah ditambahkan action listener
    public void addActionListener(ActionListener listener) {
        super.addActionListener(listener);
    }
}
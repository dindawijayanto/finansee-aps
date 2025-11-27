package com.finansee.view.components;

import javax.swing.*;
import java.awt.*;

public class ArticleCardPlaceholder extends JPanel {
    public ArticleCardPlaceholder() {
        setLayout(new BorderLayout(10, 0)); // Tambahkan margin horizontal
        setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        setBackground(new Color(245, 245, 245)); // Background lebih terang

        // Placeholder Image (Icon/Label)
        JLabel imageLabel = new JLabel("[Image of Article] ", SwingConstants.CENTER);
        imageLabel.setPreferredSize(new Dimension(60, 60));

        // Detail Teks
        JLabel textLabel = new JLabel("<html><b>Tips Hemat Pangkal Kaya</b><br>Oleh Finansee Team</html>", SwingConstants.LEFT);

        add(imageLabel, BorderLayout.WEST);
        add(textLabel, BorderLayout.CENTER);
        setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));
    }
}
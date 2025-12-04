package com.finansee.view.components;

import com.finansee.model.SavingsGoal;
import com.finansee.util.FormatUtil;
import javax.swing.*;
import java.awt.*;

public class GoalItem extends JPanel {
    public GoalItem(SavingsGoal goal) {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(5, 0, 15, 0)); // Margin bawah ditambah
        setBackground(Color.WHITE);

        // 1. Hitung Progress
        // Gunakan getSavedAmount() (Model Baru)
        double saved = goal.getSavedAmount() != null ? goal.getSavedAmount() : 0.0;
        double target = goal.getTargetAmount() != null ? goal.getTargetAmount() : 1.0; // Avoid div by zero

        int progressPercent = (int) ((saved / target) * 100);
        if (progressPercent > 100) progressPercent = 100;

        // 2. ProgressBar
        JProgressBar progressBar = new JProgressBar(0, 100);
        progressBar.setValue(progressPercent);
        progressBar.setStringPainted(true); // Tampilkan angka %
        progressBar.setForeground(new Color(106, 90, 205)); // Warna Ungu Default
        progressBar.setBackground(new Color(230, 230, 250)); // Lavender background

        // 3. Label Judul & Nominal
        JLabel title = new JLabel(goal.getTitle());
        title.setFont(new Font("SansSerif", Font.BOLD, 14));

        String strSaved = FormatUtil.formatRupiah(saved);
        String strTarget = FormatUtil.formatRupiah(target);

        JLabel amountLabel = new JLabel("<html><span style='color:green'>" + strSaved + "</span> / " + strTarget + "</html>");
        amountLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));

        // Panel Detail (Judul kiri, Uang kanan)
        JPanel detailPanel = new JPanel(new BorderLayout());
        detailPanel.setBackground(Color.WHITE);
        detailPanel.add(title, BorderLayout.WEST);
        detailPanel.add(amountLabel, BorderLayout.EAST);
        detailPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 5, 0));

        add(detailPanel, BorderLayout.NORTH);
        add(progressBar, BorderLayout.CENTER);

        setMaximumSize(new Dimension(Integer.MAX_VALUE, 65));
    }
}
package com.finansee.view.components;

import com.finansee.model.SavingsGoal;
import javax.swing.*;
import java.awt.*;
import com.finansee.util.FormatUtil; // Import FormatUtil

public class GoalItem extends JPanel {
    public GoalItem(SavingsGoal goal) {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
        setBackground(Color.WHITE);

        // Hitung progress dan inisialisasi ProgressBar
        JProgressBar progressBar = new JProgressBar(0, 100);
        double progress = (goal.getCurrentAmount() / goal.getTargetAmount()) * 100;
        progressBar.setValue((int) progress);

        // Set warna dari kode Hex di database
        try {
            progressBar.setForeground(Color.decode(goal.getColorCode()));
        } catch (Exception e) {
            progressBar.setForeground(Color.GRAY);
        }

        // Teks Detail
        JLabel title = new JLabel(goal.getTitle());
        String current = FormatUtil.formatRupiah(goal.getCurrentAmount());
        String target = FormatUtil.formatRupiah(goal.getTargetAmount());
        JLabel amount = new JLabel(current + " / " + target);

        JPanel detailPanel = new JPanel(new BorderLayout());
        detailPanel.setBackground(Color.WHITE);
        detailPanel.add(title, BorderLayout.WEST);
        detailPanel.add(amount, BorderLayout.EAST);

        add(detailPanel, BorderLayout.NORTH);
        add(progressBar, BorderLayout.CENTER);
        setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
    }
}
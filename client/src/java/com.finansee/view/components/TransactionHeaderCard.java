package com.finansee.view.components;

import com.finansee.util.FormatUtil;

import javax.swing.*;
import java.awt.*;

public class TransactionHeaderCard extends JPanel {
    private JLabel lblBalance, lblIncome, lblExpense;

    public TransactionHeaderCard() {
        setLayout(new BorderLayout());
        setBackground(new Color(106, 90, 205)); // Ungu
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // 1. Judul Halaman
        JLabel lblTitle = new JLabel("Transaction", SwingConstants.CENTER);
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("SansSerif", Font.BOLD, 18));
        add(lblTitle, BorderLayout.NORTH);

        // 2. Total Balance (di tengah)
        JPanel balancePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        balancePanel.setOpaque(false);
        lblBalance = new JLabel("Rp0,00");
        lblBalance.setFont(new Font("SansSerif", Font.BOLD, 32));
        lblBalance.setForeground(Color.WHITE);
        balancePanel.add(lblBalance);
        add(balancePanel, BorderLayout.CENTER);

        // 3. Income & Expense Cards (di bawah)
        JPanel summaryContainer = new JPanel(new GridLayout(1, 2, 10, 0));
        summaryContainer.setOpaque(false);

        lblIncome = new JLabel("In: Rp0,00");
        lblExpense = new JLabel("Out: Rp0,00");

        // [Dalam implementasi penuh, Anda akan membuat custom JPanel untuk Income/Expense Card yang lebih detail]

        summaryContainer.add(createSummaryCard("Income", lblIncome, new Color(0, 150, 0)));
        summaryContainer.add(createSummaryCard("Expense", lblExpense, Color.RED));

        add(summaryContainer, BorderLayout.SOUTH);
    }

    private JPanel createSummaryCard(String title, JLabel valueLabel, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));

        valueLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        valueLabel.setForeground(color);

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);

        return card;
    }

    public void updateSummary(double balance, double income, double expense) {
        // Method ini akan dipanggil dari TransactionsPanel untuk update nilai
        String balanceStr = FormatUtil.formatRupiah(balance); // Asumsi FormatUtil di-import/diakses
        lblBalance.setText(balanceStr);
        lblIncome.setText("In: " + FormatUtil.formatRupiah(income));
        lblExpense.setText("Out: " + FormatUtil.formatRupiah(expense));
    }
}
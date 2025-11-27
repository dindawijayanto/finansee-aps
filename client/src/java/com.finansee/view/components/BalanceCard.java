package com.finansee.view.components;

import com.finansee.util.FormatUtil;
import javax.swing.*;
import java.awt.*;

public class BalanceCard extends JPanel {
    private JLabel lblBalance;
    private JLabel lblIncome;
    private JLabel lblExpense;

    public BalanceCard() {
        setLayout(new BorderLayout());
        setBackground(new Color(106, 90, 205)); // Ungu SlateBlue
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Round corner effect bisa ditambahkan dengan override paintComponent

        JLabel lblTitle = new JLabel("Total Balance");
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("SansSerif", Font.PLAIN, 14));

        lblBalance = new JLabel("Rp 0");
        lblBalance.setForeground(Color.WHITE);
        lblBalance.setFont(new Font("SansSerif", Font.BOLD, 28));

        JPanel pnlStats = new JPanel(new GridLayout(1, 2));
        pnlStats.setOpaque(false);

        lblIncome = new JLabel("In: Rp 0");
        lblIncome.setForeground(new Color(144, 238, 144)); // Light Green

        lblExpense = new JLabel("Out: Rp 0");
        lblExpense.setForeground(new Color(255, 182, 193)); // Light Pink

        pnlStats.add(lblIncome);
        pnlStats.add(lblExpense);

        add(lblTitle, BorderLayout.NORTH);
        add(lblBalance, BorderLayout.CENTER);
        add(pnlStats, BorderLayout.SOUTH);
    }

    public void updateData(double balance, double income, double expense) {
        lblBalance.setText(FormatUtil.formatRupiah(balance));
        lblIncome.setText("In: " + FormatUtil.formatRupiah(income));
        lblExpense.setText("Out: " + FormatUtil.formatRupiah(expense));
    }
}
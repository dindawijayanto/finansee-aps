package com.finansee.view;

import com.finansee.view.dialog.AddGoalDialog;
import com.finansee.view.dialog.AddTransactionDialog;
import com.finansee.view.components.SelectionCard;
import javax.swing.*;
import java.awt.*;

public class AddSelectionPanel extends JPanel {
    private MainFrame parentFrame;

    public AddSelectionPanel(MainFrame parentFrame) {
        this.parentFrame = parentFrame;
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        // Header
        JLabel header = new JLabel("Tambah Baru", SwingConstants.CENTER);
        header.setFont(new Font("SansSerif", Font.BOLD, 20));
        header.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        add(header, BorderLayout.NORTH);

        // Body (3 Kotak/Kartu)
        JPanel selectionContainer = new JPanel(new GridLayout(3, 1, 15, 15));
        selectionContainer.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        selectionContainer.setBackground(Color.WHITE);

        // --- KOTAK 1: INCOME ---
        SelectionCard incomeCard = new SelectionCard("Pemasukan", "Tambah saldo/gaji", new Color(0, 150, 0));
        incomeCard.addActionListener(e -> showAddTransactionDialog("INCOME"));
        selectionContainer.add(incomeCard);

        // --- KOTAK 2: EXPENSES ---
        SelectionCard expenseCard = new SelectionCard("Pengeluaran", "Bayar tagihan/beli barang", Color.RED);
        expenseCard.addActionListener(e -> showAddTransactionDialog("EXPENSE"));
        selectionContainer.add(expenseCard);

        // --- KOTAK 3: GOALS ---
        SelectionCard goalCard = new SelectionCard("Target Tabungan", "Set target dana", new Color(106, 90, 205));
        goalCard.addActionListener(e -> showAddGoalDialog());
        selectionContainer.add(goalCard);

        add(selectionContainer, BorderLayout.CENTER);
    }

    private void showAddTransactionDialog(String type) {
        AddTransactionDialog dialog = new AddTransactionDialog(parentFrame, type);
        dialog.setVisible(true);

        // --- LOGIC BARU DI SINI ---
        // Code di bawah ini baru jalan setelah dialog DITUTUP (disimpan/cancel)

        parentFrame.showPanel("Dashboard"); // Kembali ke dashboard
        parentFrame.refreshAll();           // PAKSA RELOAD SEMUA DATA
    }

    private void showAddGoalDialog() {
        AddGoalDialog dialog = new AddGoalDialog(parentFrame);
        dialog.setVisible(true);

        // --- LOGIC BARU DI SINI ---
        parentFrame.showPanel("Dashboard");
        parentFrame.refreshAll();           // PAKSA RELOAD SEMUA DATA
    }
}
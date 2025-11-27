package com.finansee.view;

import com.finansee.controller.TransactionsController;
import com.finansee.model.Transaction;
import com.finansee.view.components.TransactionHeaderCard;
import com.finansee.view.components.TransactionListItem;
import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class TransactionsPanel extends JPanel {
    private TransactionsController controller;
    private JPanel listContainer;
    private TransactionHeaderCard headerCard;
    private MainFrame parentFrame;

    public TransactionsPanel(MainFrame parentFrame) {
        this.parentFrame = parentFrame;
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        // Inisialisasi Controller
        controller = new TransactionsController(this);

        // Header Panel (Total Balance, Income, Expense)
        headerCard = new TransactionHeaderCard();
        headerCard.setPreferredSize(new Dimension(getWidth(), 250)); // Placeholder height

        // Container untuk Daftar Transaksi
        listContainer = new JPanel();
        listContainer.setLayout(new BoxLayout(listContainer, BoxLayout.Y_AXIS));
        listContainer.setBackground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(listContainer);
        scrollPane.setBorder(null);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        add(headerCard, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Load Data saat panel dimuat
        controller.loadAllData();
    }

    public void updateTransactionList(Map<String, List<Transaction>> groupedTransactions) {
        listContainer.removeAll();

        if (groupedTransactions.isEmpty()) {
            showError("Tidak ada riwayat transaksi.");
            return;
        }

        // Render Data Group by Month
        groupedTransactions.keySet().stream()
                .sorted(java.util.Collections.reverseOrder()) // Urutkan bulan dari terbaru
                .forEach(month -> {
                    // Judul Bulan (e.g., April 2025)
                    JLabel monthLabel = new JLabel("<html><b>" + month + "</b></html>");
                    monthLabel.setBorder(BorderFactory.createEmptyBorder(10, 15, 5, 15));
                    monthLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
                    listContainer.add(monthLabel);

                    // List Transaksi di bulan tersebut
                    List<Transaction> transactions = groupedTransactions.get(month);
                    transactions.forEach(trans -> {
                        listContainer.add(new TransactionListItem(trans));
                    });
                });

        // Update Header Summary (Data ini harusnya di-fetch terpisah, tapi untuk simplifikasi kita asumsikan DashboardData sudah ter-update)
        // [Untuk keperluan project ini, logic header akan dimock/diambil dari DashboardService jika diperlukan]

        listContainer.revalidate();
        listContainer.repaint();
    }

    public void showError(String message) {
        listContainer.removeAll();
        listContainer.add(new JLabel("Error: " + message, SwingConstants.CENTER));
        listContainer.revalidate();
        listContainer.repaint();
    }
}
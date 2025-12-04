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

    public TransactionsPanel(MainFrame parentFrame) {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        controller = new TransactionsController(this);

        // Header Panel Placeholder
        headerCard = new TransactionHeaderCard();
        headerCard.setPreferredSize(new Dimension(getWidth(), 180));

        // Container List
        listContainer = new JPanel();
        listContainer.setLayout(new BoxLayout(listContainer, BoxLayout.Y_AXIS));
        listContainer.setBackground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(listContainer);
        scrollPane.setBorder(null);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16); // Scroll lebih smooth

        add(headerCard, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        controller.loadAllData();
    }

    public void reload() {
        controller.loadAllData();
    }

    public void updateTransactionList(Map<String, List<Transaction>> groupedTransactions) {
        listContainer.removeAll();

        if (groupedTransactions == null || groupedTransactions.isEmpty()) {
            showError("Belum ada transaksi.");
            return;
        }

        // Render Data: Group by Key (Bulan)
        // Note: Sorting Key String ("April 2025") secara default alfabetis.
        // Idealnya backend/controller mengirim LinkedHashMap agar urutan terjaga.
        groupedTransactions.forEach((month, transactions) -> {
            // Label Bulan
            JLabel monthLabel = new JLabel("<html><b>" + month + "</b></html>");
            monthLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
            monthLabel.setForeground(Color.GRAY);
            monthLabel.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));
            monthLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

            // Panel wrapper agar label rata kiri
            JPanel labelPanel = new JPanel(new BorderLayout());
            labelPanel.setBackground(Color.WHITE);
            labelPanel.add(monthLabel, BorderLayout.WEST);
            labelPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

            listContainer.add(labelPanel);

            // List Item Transaksi
            for (Transaction trans : transactions) {
                // Pastikan TransactionListItem kompatibel dengan Transaction model baru
                listContainer.add(new TransactionListItem(trans));
                listContainer.add(Box.createVerticalStrut(5)); // Spasi antar item
            }
        });

        listContainer.revalidate();
        listContainer.repaint();
    }

    public void showError(String message) {
        listContainer.removeAll();
        JLabel lbl = new JLabel(message, SwingConstants.CENTER);
        lbl.setFont(new Font("SansSerif", Font.ITALIC, 12));
        lbl.setForeground(Color.GRAY);
        listContainer.add(lbl);
        listContainer.revalidate();
        listContainer.repaint();
    }
}
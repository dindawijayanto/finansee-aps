package com.finansee.view;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private static final int WIDTH = 400;
    private static final int HEIGHT = 700;

    private JPanel cardPanel;
    private CardLayout cardLayout;

    public MainFrame() {
        setTitle("Finansee");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(WIDTH, HEIGHT);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        // 1. Tambahkan halaman Dashboard yang sudah ada
        DashboardPanel dashboardPanel = new DashboardPanel();
        cardPanel.add(dashboardPanel, "Dashboard");

        // 2. Tambahkan halaman Seleksi Tambah (AddSelectionPanel)
        AddSelectionPanel selectionPanel = new AddSelectionPanel(this);
        cardPanel.add(selectionPanel, "AddSelection");

        add(cardPanel, BorderLayout.CENTER);

        // Setup Navigation Bar (Footer)
        JPanel navbar = createNavBar();
        add(navbar, BorderLayout.SOUTH);

        // Tampilkan halaman Dashboard saat pertama kali dibuka
        cardLayout.show(cardPanel, "Dashboard");

        AnalysisPanel analysisPanel = new AnalysisPanel();
        cardPanel.add(analysisPanel, "Analysis");

        TransactionsPanel transactionsPanel = new TransactionsPanel(this);
        cardPanel.add(transactionsPanel, "Transactions");
    }

    private JPanel createNavBar() {
        JPanel navbar = new JPanel(new GridLayout(1, 5));
        navbar.setPreferredSize(new Dimension(WIDTH, 60));
        navbar.setBackground(new Color(233, 243, 255));

        String[] icons = {"Home", "Wallet", "+", "Chart", "User"};

        for (String icon : icons) {
            JButton btn = new JButton(icon);
            btn.setBorderPainted(false);
            btn.setContentAreaFilled(false);
            btn.setFont(new Font("SansSerif", Font.BOLD, 14));

            final String iconName = icon;

            if (icon.equals("+")) {
                btn.setFont(new Font("SansSerif", Font.BOLD, 24));
                btn.setForeground(new Color(106, 90, 205));
                btn.addActionListener(e -> cardLayout.show(cardPanel, "AddSelection"));
            } else if (icon.equals("Home")) {
                btn.setForeground(new Color(106, 90, 205)); // Ungu (Active)
                btn.addActionListener(e -> cardLayout.show(cardPanel, "Dashboard"));
            } else if (icon.equals("Wallet")) { // <-- FIX NAVIGASI WALLET
                btn.setForeground(Color.GRAY);
                btn.addActionListener(e -> cardLayout.show(cardPanel, "Transactions")); // Panggil panel Transactions
            } else if (icon.equals("Chart")) { // <-- FIX NAVIGASI CHART
                btn.setForeground(Color.GRAY);
                btn.addActionListener(e -> cardLayout.show(cardPanel, "Analysis")); // Panggil panel Analysis
            } else {
                btn.setForeground(Color.GRAY);
                btn.addActionListener(e -> JOptionPane.showMessageDialog(this, "Halaman " + iconName + " belum diimplementasikan."));
            }

            navbar.add(btn);
        }
        return navbar;
    }

    public void showPanel(String name) {
        cardLayout.show(cardPanel, name);
    }

    public void refreshDashboard() {
        // Cari panel Dashboard
        Component[] components = cardPanel.getComponents();
        for (Component component : components) {
            if (component instanceof DashboardPanel) {
                ((DashboardPanel) component).getController().loadDashboardData();
                break;
            }
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            new MainFrame().setVisible(true);
        });
    }
}
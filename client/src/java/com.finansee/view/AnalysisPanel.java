package com.finansee.view;

import com.finansee.controller.AnalysisViewController;
import com.finansee.model.DailySummary;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class AnalysisPanel extends JPanel {
    private AnalysisViewController controller;
    private JPanel chartContainer;

    public AnalysisPanel() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        // --- GANTI HEADER STATIS DENGAN PANEL KONTROL ---
        JPanel controlPanel = createControlPanel();
        add(controlPanel, BorderLayout.NORTH);

        chartContainer = new JPanel(new BorderLayout());
        chartContainer.setBackground(Color.WHITE);
        add(chartContainer, BorderLayout.CENTER);

        controller = new AnalysisViewController(this);
        // Load data harian secara default
        controller.loadAndRenderChart();
    }

    private JPanel createControlPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        // Judul Utama
        JLabel header = new JLabel("Analisis Keuangan Harian", SwingConstants.CENTER);
        header.setFont(new Font("SansSerif", Font.BOLD, 20));
        mainPanel.add(header, BorderLayout.NORTH);

        // Container 3 Tombol
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(Color.WHITE);

        String[] periodes = {"Harian", "Mingguan", "Bulanan"};
        for (String periode : periodes) {
            JButton btn = new JButton(periode);
            btn.setFont(new Font("SansSerif", Font.PLAIN, 12));

            // Logika Aksi untuk setiap tombol (sementara hanya memanggil load harian)
            btn.addActionListener(e -> {
                // Di masa depan, di sini akan ada logic:
                // controller.loadAndRenderChart(periode); 

                // Saat ini, kita hanya me-reload data harian
                controller.loadAndRenderChart();
                JOptionPane.showMessageDialog(this, "Fitur " + periode + " akan diimplementasikan.", "Pilih Periode", JOptionPane.INFORMATION_MESSAGE);
            });

            // Tandai tombol 'Harian' sebagai default active
            if (periode.equals("Harian")) {
                btn.setBackground(new Color(106, 90, 205)); // Ungu
                btn.setForeground(Color.WHITE);
            }

            buttonPanel.add(btn);
        }

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        return mainPanel;
    }

    public void renderChart(List<DailySummary> data) {
        chartContainer.removeAll();

        if (data == null || data.isEmpty()) {
            chartContainer.add(new JLabel("Tidak ada data transaksi untuk analisis.", SwingConstants.CENTER));
        } else {
            JFreeChart chart = createChartDataset(data);
            ChartPanel chartPanel = new ChartPanel(chart);
            chartContainer.add(chartPanel, BorderLayout.CENTER);
        }

        chartContainer.revalidate();
        chartContainer.repaint();
    }

    public JFreeChart createChartDataset(List<DailySummary> data) {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        // ... (Logic pembuatan dataset JFreeChart tetap sama)

        for (DailySummary summary : data) {
            String dateLabel = summary.getDate().toString();

            dataset.addValue(summary.getIncome(), "Pemasukan", dateLabel);
            dataset.addValue(summary.getExpense(), "Pengeluaran", dateLabel);
        }

        JFreeChart barChart = ChartFactory.createBarChart(
                "Ringkasan Harian (Income vs Expense)",
                "Tanggal",
                "Jumlah (Rp)",
                dataset,
                PlotOrientation.VERTICAL,
                true, true, false);

        barChart.getCategoryPlot().getRenderer().setSeriesPaint(0, new Color(0, 150, 0));
        barChart.getCategoryPlot().getRenderer().setSeriesPaint(1, Color.RED);

        return barChart;
    }
}
package com.finansee.view;

import com.finansee.controller.AnalysisViewController;
import com.finansee.model.PeriodSummary; // Gunakan Model Baru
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
    private JButton btnDaily, btnWeekly, btnMonthly;

    public AnalysisPanel() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        controller = new AnalysisViewController(this);

        // Header & Kontrol
        JPanel controlPanel = createControlPanel();
        add(controlPanel, BorderLayout.NORTH);

        // Container Chart
        chartContainer = new JPanel(new BorderLayout());
        chartContainer.setBackground(Color.WHITE);
        add(chartContainer, BorderLayout.CENTER);

        // Load Default (Harian)
        loadData("DAILY");
    }
    public void reloadDefault() {
        // Reload dengan filter default (misal DAILY)
        // Atau simpan state terakhir
        controller.loadAndRenderChart("DAILY");
    }
    private JPanel createControlPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        JLabel header = new JLabel("Analisis Keuangan", SwingConstants.CENTER);
        header.setFont(new Font("SansSerif", Font.BOLD, 20));
        mainPanel.add(header, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(Color.WHITE);

        // Inisialisasi Tombol
        btnDaily = createFilterButton("Harian", "DAILY");
        btnWeekly = createFilterButton("Mingguan", "WEEKLY");
        btnMonthly = createFilterButton("Bulanan", "MONTHLY");

        buttonPanel.add(btnDaily);
        buttonPanel.add(btnWeekly);
        buttonPanel.add(btnMonthly);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        return mainPanel;
    }

    private JButton createFilterButton(String label, String type) {
        JButton btn = new JButton(label);
        btn.setFont(new Font("SansSerif", Font.PLAIN, 12));
        btn.setFocusPainted(false);
        btn.addActionListener(e -> {
            resetButtonStyles();
            btn.setBackground(new Color(106, 90, 205)); // Ungu Aktif
            btn.setForeground(Color.WHITE);
            loadData(type);
        });
        return btn;
    }

    private void resetButtonStyles() {
        JButton[] buttons = {btnDaily, btnWeekly, btnMonthly};
        for (JButton btn : buttons) {
            btn.setBackground(UIManager.getColor("Button.background"));
            btn.setForeground(Color.BLACK);
        }
    }

    // Memanggil Controller dengan Parameter Tipe
    private void loadData(String type) {
        controller.loadAndRenderChart(type);
    }

    // Method yang dipanggil oleh SwingWorker Controller setelah data siap
    public void renderChart(List<PeriodSummary> data) {
        chartContainer.removeAll();

        if (data == null || data.isEmpty()) {
            chartContainer.add(new JLabel("Tidak ada data transaksi untuk periode ini.", SwingConstants.CENTER));
        } else {
            JFreeChart chart = createChartDataset(data);
            ChartPanel chartPanel = new ChartPanel(chart);
            chartPanel.setDisplayToolTips(true);
            chartContainer.add(chartPanel, BorderLayout.CENTER);
        }

        chartContainer.revalidate();
        chartContainer.repaint();
    }

    private JFreeChart createChartDataset(List<PeriodSummary> data) {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        for (PeriodSummary summary : data) {
            // Gunakan getStartDate() sesuai model baru
            String dateLabel = summary.getStartDate().toString();

            // Konversi Double ke Number untuk dataset
            dataset.addValue(summary.getIncome(), "Pemasukan", dateLabel);
            dataset.addValue(summary.getExpense(), "Pengeluaran", dateLabel);
        }

        JFreeChart barChart = ChartFactory.createBarChart(
                "", // Judul chart dikosongkan agar lebih bersih
                "Periode",
                "Jumlah (Rp)",
                dataset,
                PlotOrientation.VERTICAL,
                true, true, false);

        // Custom Warna Bar
        barChart.getCategoryPlot().getRenderer().setSeriesPaint(0, new Color(0, 150, 0)); // Hijau
        barChart.getCategoryPlot().getRenderer().setSeriesPaint(1, Color.RED); // Merah
        barChart.setBackgroundPaint(Color.WHITE);
        barChart.getPlot().setBackgroundPaint(Color.WHITE);

        return barChart;
    }
}
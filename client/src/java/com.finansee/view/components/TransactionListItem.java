package com.finansee.view.components;

import com.finansee.model.Transaction;
import com.finansee.util.FormatUtil;
import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;

public class TransactionListItem extends JPanel {
    private static final SimpleDateFormat DATE_FMT = new SimpleDateFormat("dd MMM");

    public TransactionListItem(Transaction trans) {
        setLayout(new BorderLayout(10, 5)); // Gap horizontal 10
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(240, 240, 240)), // Garis pemisah halus
                BorderFactory.createEmptyBorder(10, 5, 10, 5)
        ));
        setBackground(Color.WHITE);

        // --- BAGIAN KIRI: Icon & Detail ---
        JPanel leftPanel = new JPanel(new BorderLayout(10, 0));
        leftPanel.setBackground(Color.WHITE);

        // 1. Icon Placeholder (Lingkaran Warna)
        JLabel iconLabel = new JLabel("●"); // Simbol bulat sederhana
        iconLabel.setFont(new Font("SansSerif", Font.PLAIN, 24));
        // Warna icon berdasarkan tipe
        if ("EXPENSE".equalsIgnoreCase(trans.getType())) {
            iconLabel.setForeground(new Color(255, 100, 100)); // Merah Soft
        } else {
            iconLabel.setForeground(new Color(100, 200, 100)); // Hijau Soft
        }
        leftPanel.add(iconLabel, BorderLayout.WEST);

        // 2. Judul & Kategori
        JPanel textPanel = new JPanel(new GridLayout(2, 1));
        textPanel.setBackground(Color.WHITE);

        JLabel titleLabel = new JLabel(trans.getTitle());
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 14));

        // Gunakan getCategoryName() sesuai Model Baru
        String catName = trans.getCategoryName() != null ? trans.getCategoryName() : "Uncategorized";
        // Tambahkan Tanggal
        String dateStr = trans.getDate() != null ? DATE_FMT.format(trans.getDate()) : "";

        JLabel metaLabel = new JLabel(catName + " • " + dateStr);
        metaLabel.setFont(new Font("SansSerif", Font.PLAIN, 11));
        metaLabel.setForeground(Color.GRAY);

        textPanel.add(titleLabel);
        textPanel.add(metaLabel);
        leftPanel.add(textPanel, BorderLayout.CENTER);

        // --- BAGIAN KANAN: Nominal ---
        // Gunakan formatRupiah
        String amountStr = FormatUtil.formatRupiah(trans.getAmount());

        // Tambahkan tanda + atau -
        if ("EXPENSE".equalsIgnoreCase(trans.getType())) {
            amountStr = "- " + amountStr;
        } else {
            amountStr = "+ " + amountStr;
        }

        JLabel amountLabel = new JLabel(amountStr);
        amountLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        amountLabel.setForeground("EXPENSE".equalsIgnoreCase(trans.getType()) ? Color.RED : new Color(0, 150, 0));

        add(leftPanel, BorderLayout.CENTER);
        add(amountLabel, BorderLayout.EAST);

        setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
    }
}
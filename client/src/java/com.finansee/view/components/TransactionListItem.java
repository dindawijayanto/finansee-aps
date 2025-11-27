package com.finansee.view.components;

import com.finansee.model.Transaction;
import com.finansee.util.FormatUtil; // Assuming FormatUtil exists here
import javax.swing.*;
import java.awt.*;

public class TransactionListItem extends JPanel {
    public TransactionListItem(Transaction trans) {
        // Simple display logic
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));
        setBackground(Color.WHITE);

        JLabel title = new JLabel(trans.getTitle() + (trans.getCategory() != null ? " (" + trans.getCategory() + ")" : ""));

        // Format Rupiah dan tentukan warna
        String formattedAmount = FormatUtil.formatRupiah(trans.getAmount());
        JLabel amount = new JLabel((trans.getType().equals("EXPENSE") ? "- " : "+ ") + formattedAmount);

        amount.setForeground(trans.getType().equals("EXPENSE") ? Color.RED : new Color(0, 150, 0)); // Hijau gelap

        add(title, BorderLayout.WEST);
        add(amount, BorderLayout.EAST);
        setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
    }
}
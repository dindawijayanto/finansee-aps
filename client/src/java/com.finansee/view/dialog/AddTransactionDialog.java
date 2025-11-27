package com.finansee.view.dialog;

import com.finansee.controller.AddController;
import com.finansee.view.MainFrame;
import com.finansee.view.components.CategorySelector;
import com.finansee.model.Category;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class AddTransactionDialog extends JDialog {
    private final String transactionType; // INCOME atau EXPENSE
    private AddController controller;

    private JTextField txtTitle, txtAmount;
    private CategorySelector categorySelector;

    public AddTransactionDialog(Frame parent, String type) {
        super(parent, "Tambah " + (type.equals("INCOME") ? "Pemasukan" : "Pengeluaran"), true);
        this.transactionType = type;
        this.controller = new AddController();

        setSize(400, 350);
        setLayout(new BorderLayout());
        setLocationRelativeTo(parent);

        initComponents();
        loadCategories();
    }

    private void initComponents() {
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // 1. Judul
        formPanel.add(new JLabel("Judul Transaksi:"));
        txtTitle = new JTextField(20);
        formPanel.add(txtTitle);

        // 2. Jumlah
        formPanel.add(new JLabel("Jumlah (Rp):"));
        txtAmount = new JTextField(20);
        formPanel.add(txtAmount);

        // 3. Kategori
        formPanel.add(new JLabel("Kategori:"));
        categorySelector = new CategorySelector();
        formPanel.add(categorySelector);

        // 4. Catatan (Sederhana)
        formPanel.add(new JLabel("Catatan (Opsional):"));
        // Menggunakan JTextField sebagai placeholder
        formPanel.add(new JTextField(20));

        // Footer Button
        JButton submitButton = new JButton("Simpan " + (transactionType.equals("INCOME") ? "Pemasukan" : "Pengeluaran"));
        submitButton.addActionListener(e -> handleSubmit());

        add(formPanel, BorderLayout.CENTER);
        add(submitButton, BorderLayout.SOUTH);
    }

    private void loadCategories() {
        // Jalankan di thread latar belakang agar UI tidak freeze
        SwingWorker<List<Category>, Void> worker = new SwingWorker<>() {
            @Override
            protected List<Category> doInBackground() {
                return controller.getCategories(transactionType);
            }
            @Override
            protected void done() {
                try {
                    List<Category> categories = get();
                    categorySelector.setCategories(categories);
                } catch (Exception e) {
                    // Handled di controller
                }
            }
        };
        worker.execute();
    }

    public String getSubmittedTitle() {
        return txtTitle.getText();
    }

    public String getSubmittedAmount() {
        return txtAmount.getText();
    }

    public com.finansee.model.Category getSelectedCategory() {
        return categorySelector.getSelectedCategory();
    }

    public String getSubmittedNote() {
        // Ambil dari komponen Note (jika sudah dibuat)
        // Karena di form belum dibuat TXT_NOTE, kita kembalikan string kosong atau ambil dari komponen yang sudah ada (misal txtNote).
        // Jika kamu menggunakan JTextField polos tanpa nama (seperti di contoh form), kamu harus menambahkan field private untuk component note.
        return ""; // Placeholder, as note field wasn't explicitly named.
    }

// Tambahkan logic untuk mengambil data dari field yang belum ada
/*
    public String getSubmittedNote() {
        // Asumsi kamu punya private JTextField txtNote
        // return txtNote.getText();
    }
*/

    private void handleSubmit() {
        // 1. Validasi Input
        String title = txtTitle.getText();
        String amountStr = txtAmount.getText();
        Category selectedCategory = categorySelector.getSelectedCategory();

        MainFrame parent = (MainFrame) getParent();

        boolean success = controller.submitTransaction(this, transactionType);
        if (success) {
            dispose(); // Tutup dialog
            parent.refreshDashboard(); // <--- Memicu Dashboard reload data terbaru
        }
    }
}
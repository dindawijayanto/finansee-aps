package com.finansee.view.dialog;

import com.finansee.controller.AddController;
import com.finansee.view.MainFrame;

import javax.swing.*;
import java.awt.*;
import java.util.Date; // Menggunakan util.Date untuk simplicity

public class AddGoalDialog extends JDialog {
    private AddController controller;

    private JTextField txtTitle, txtTargetAmount, txtSavedAmount;
    private JSpinner dateSpinner; // Untuk input tanggal

    public AddGoalDialog(Frame parent) {
        super(parent, "Tambah Target Tabungan", true);
        this.controller = new AddController();

        setSize(350, 250);
        setLayout(new BorderLayout());
        setLocationRelativeTo(parent);

        initComponents();
    }

    private void initComponents() {
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // 1. Judul
        formPanel.add(new JLabel("Judul Target:"));
        txtTitle = new JTextField(20);
        formPanel.add(txtTitle);

        // 2. Target Dana
        formPanel.add(new JLabel("Target Jumlah (Rp):"));
        txtTargetAmount = new JTextField(20);
        formPanel.add(txtTargetAmount);

        // 3. Jumlah Saat Ini
        formPanel.add(new JLabel("Sudah Ditabung (Rp):"));
        txtSavedAmount = new JTextField(20);
        formPanel.add(txtSavedAmount);

        // 4. Deadline
        formPanel.add(new JLabel("Deadline:"));
        SpinnerDateModel dateModel = new SpinnerDateModel(new Date(), null, null, java.util.Calendar.DAY_OF_MONTH);
        dateSpinner = new JSpinner(dateModel);
        JSpinner.DateEditor dateEditor = new JSpinner.DateEditor(dateSpinner, "dd/MM/yyyy");
        dateSpinner.setEditor(dateEditor);
        formPanel.add(dateSpinner);

        // Footer Button
        JButton submitButton = new JButton("Simpan Target");
        submitButton.addActionListener(e -> handleSubmit());

        add(formPanel, BorderLayout.CENTER);
        add(submitButton, BorderLayout.SOUTH);
    }

    // Method Publik untuk dipanggil oleh AddController
    public String getSubmittedTitle() {
        return txtTitle.getText();
    }

    public java.math.BigDecimal getSubmittedTargetAmount() throws NumberFormatException {
        // Mengkonversi input teks menjadi BigDecimal
        String amountStr = txtTargetAmount.getText();
        return new java.math.BigDecimal(amountStr);
    }

    public java.math.BigDecimal getSubmittedSavedAmount() throws NumberFormatException {
        String amountStr = txtSavedAmount.getText();
        // Jika kosong, anggap 0.00
        if (amountStr.isBlank()) return java.math.BigDecimal.ZERO;
        return new java.math.BigDecimal(amountStr);
    }

    public java.util.Date getSubmittedDeadline() {
        // Mengambil nilai dari JSpinner
        return (java.util.Date) dateSpinner.getValue();
    }

    private void handleSubmit() {
        MainFrame parent = (MainFrame) getParent();
        boolean success = controller.submitGoal(this);
        if (success) {
            parent.refreshDashboard();
        }
    }
}
package com.finansee.view;

import com.finansee.controller.DashboardViewController;
import com.finansee.model.DashboardData;
import com.finansee.model.Transaction;
import com.finansee.model.SavingsGoal;
import com.finansee.view.components.BalanceCard;
import com.finansee.view.components.TransactionListItem;
import com.finansee.view.components.GoalItem;
import com.finansee.view.components.ArticleCardPlaceholder; // <-- IMPORT BARU
import javax.swing.*;
import java.awt.*;

public class DashboardPanel extends JPanel {
    private BalanceCard balanceCard;
    private JPanel transactionsPanel;
    private JPanel goalsPanel;
    private DashboardViewController controller;

    public DashboardPanel() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(Color.WHITE);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        JLabel greeting = new JLabel("Halo, User!");
        greeting.setFont(new Font("SansSerif", Font.BOLD, 18));
        headerPanel.add(greeting, BorderLayout.WEST);

        // Main Content (Scrollable)
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        // 1. Balance Card
        balanceCard = new BalanceCard();
        balanceCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));
        contentPanel.add(balanceCard);
        contentPanel.add(Box.createVerticalStrut(20));

        // 2. Savings Goals Section
        JLabel lblGoals = new JLabel("Savings Goals");
        lblGoals.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblGoals.setAlignmentX(Component.LEFT_ALIGNMENT);
        contentPanel.add(lblGoals);
        contentPanel.add(Box.createVerticalStrut(10));

        goalsPanel = new JPanel();
        goalsPanel.setLayout(new BoxLayout(goalsPanel, BoxLayout.Y_AXIS));
        goalsPanel.setBackground(Color.WHITE);
        contentPanel.add(goalsPanel);
        contentPanel.add(Box.createVerticalStrut(20));

        // 3. Transactions Section
        JLabel lblTrans = new JLabel("Recent Transactions");
        lblTrans.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblTrans.setAlignmentX(Component.LEFT_ALIGNMENT);
        contentPanel.add(lblTrans);
        contentPanel.add(Box.createVerticalStrut(10));

        transactionsPanel = new JPanel();
        transactionsPanel.setLayout(new BoxLayout(transactionsPanel, BoxLayout.Y_AXIS));
        transactionsPanel.setBackground(Color.WHITE);
        contentPanel.add(transactionsPanel);
        contentPanel.add(Box.createVerticalStrut(20));

        // 4. Articles Section
        JLabel lblArticles = new JLabel("Articles");
        lblArticles.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblArticles.setAlignmentX(Component.LEFT_ALIGNMENT);
        contentPanel.add(lblArticles);
        contentPanel.add(Box.createVerticalStrut(10));
        // Add the imported article placeholder
        contentPanel.add(new ArticleCardPlaceholder());

        // Scroll Pane wrapper
        JScrollPane scrollPane = new JScrollPane(contentPanel);
        scrollPane.setBorder(null);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        add(headerPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Init Controller
        controller = new DashboardViewController(this);
        controller.loadDashboardData();
    }

    public void updateView(DashboardData data) {

        balanceCard.updateData(
                data.getTotalBalance() != null ? data.getTotalBalance() : 0.0,
                data.getTotalIncome() != null ? data.getTotalIncome() : 0.0,
                data.getTotalExpense() != null ? data.getTotalExpense() : 0.0
        );

        // Update Greeting
        Container headerPanel = (Container) getComponent(0);

        ((JLabel) ((BorderLayout) headerPanel.getLayout()).getLayoutComponent(BorderLayout.WEST))
                .setText("Halo, " + data.getUserName() + "!");

        // 1. Update Transactions List
        transactionsPanel.removeAll();
        if (data.getRecentTransactions() != null && !data.getRecentTransactions().isEmpty()) {
            for (Transaction trans : data.getRecentTransactions()) {
                transactionsPanel.add(new TransactionListItem(trans));
            }
        } else {
            transactionsPanel.add(new JLabel("No recent transactions found."));
        }

        // 2. Update Goals List
        goalsPanel.removeAll();
        if (data.getGoals() != null && !data.getGoals().isEmpty()) {
            for (SavingsGoal goal : data.getGoals()) {
                goalsPanel.add(new GoalItem(goal));
            }
        } else {
            goalsPanel.add(new JLabel("No goals defined."));
        }

        // Repaint UI
        revalidate();
        repaint();
    }

    public DashboardViewController getController() {
        return controller;
    }
}
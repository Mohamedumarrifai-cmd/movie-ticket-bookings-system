package view;

import javax.swing.*;
import java.awt.*;

public class MainDashboardView extends JFrame {
    // Red color theme
    private Color PRIMARY_RED = new Color(230, 70, 70);
    private Color HOVER_RED = new Color(200, 50, 50);

    public MainDashboardView() {
        setTitle("Dashboard - Popcorn");
        setSize(1066, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // --- Background Image Loading ---
        JLabel background = new JLabel();
        try {
            ImageIcon bgIcon = new ImageIcon("resources/images/mainview.jpg");
            Image scaled = bgIcon.getImage().getScaledInstance(1066, 600, Image.SCALE_SMOOTH);
            background.setIcon(new ImageIcon(scaled));
        } catch (Exception e) {
            background.setBackground(new Color(20, 20, 30));
            background.setOpaque(true);
            System.out.println("Background image not found, using dark color.");
        }
        background.setLayout(new BorderLayout());

        // --- Bottom Panel for Buttons ---
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 0)); // Buttons දකුණු පසට
        bottomPanel.setOpaque(false);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 40, 40)); // පහළින් සහ දකුණින් ඉඩ තැබීම

        // 1. LOGIN BUTTON
        JButton loginBtn = createRedButton("🔑 LOGIN");
        loginBtn.addActionListener(e -> {
            new LoginView(); // ඔයාගේ LoginView එකට යන්න
            dispose();
        });

        // 2. REGISTER BUTTON
        JButton registerBtn = createRedButton("📝 REGISTER");
        registerBtn.addActionListener(e -> {
            new RegisterView();
            dispose();
        });

        // Buttons පැනල් එකට එකතු කිරීම
        bottomPanel.add(loginBtn);
        bottomPanel.add(registerBtn);

        // Background එකට පහළින් Buttons එකතු කිරීම
        background.add(bottomPanel, BorderLayout.SOUTH);

        add(background);
        setVisible(true);
    }

    // --- රතු පාට Button එකක් සාදන පොදු Method එක ---
    private JButton createRedButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 16));
        btn.setForeground(Color.WHITE);
        btn.setBackground(PRIMARY_RED);

        // Swing Color Fix
        btn.setContentAreaFilled(false);
        btn.setOpaque(true);

        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(12, 30, 12, 30)); // Button එක ඇතුළත ඉඩ
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Hover Effect
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(HOVER_RED);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(PRIMARY_RED);
            }
        });

        return btn;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainDashboardView());
    }
}
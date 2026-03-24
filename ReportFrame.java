package view;

import controller.ReportController;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.print.PrinterException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ReportFrame extends JFrame {
    private ReportController rc = new ReportController();
    private JLabel lblTotalMembers, lblTotalMovies, lblTotalTheaters, lblTotalShows;
    private JLabel lblTotalBookings, lblConfirmedBookings, lblTotalRevenue, lblTodayRevenue;
    private JLabel lblTodayBookings, lblSuccessRate, lblDate;
    private JButton btnRefresh, btnPrint, btnExport;
    private Color P = new Color(230,70,70), B = new Color(20,20,30), C = new Color(30,30,40), W = Color.WHITE;

    public ReportFrame() {
        setTitle("Admin Reports - Popcorn");
        setSize(750, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(B);

        // Title Bar
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(B);
        top.setBorder(BorderFactory.createEmptyBorder(15,20,15,20));
        JLabel title = new JLabel("📊 SYSTEM REPORTS");
        title.setFont(new Font("Arial",Font.BOLD,24));
        title.setForeground(P);
        JButton close = new JButton("✖");
        close.setFont(new Font("Arial",Font.BOLD,16));
        close.setForeground(W);
        close.setBackground(B);
        close.setBorderPainted(false);
        close.addActionListener(e->dispose());
        top.add(title,"West");
        top.add(close,"East");
        main.add(top,"North");

        // Content
        JPanel content = new JPanel(new BorderLayout(20,20));
        content.setBackground(B);
        content.setBorder(BorderFactory.createEmptyBorder(20,30,30,30));

        // Date Panel
        JPanel datePanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        datePanel.setBackground(B);
        lblDate = new JLabel();
        lblDate.setForeground(new Color(150,150,150));
        datePanel.add(lblDate);
        content.add(datePanel,"North");

        // Stats Grid
        JPanel statsPanel = new JPanel(new GridLayout(2,5,15,20));
        statsPanel.setBackground(B);

        addStatCard(statsPanel, "👥", "Total Users", lblTotalMembers = new JLabel());
        addStatCard(statsPanel, "🎬", "Total Movies", lblTotalMovies = new JLabel());
        addStatCard(statsPanel, "🏛️", "Total Theaters", lblTotalTheaters = new JLabel());
        addStatCard(statsPanel, "🎭", "Active Shows", lblTotalShows = new JLabel());
        addStatCard(statsPanel, "🎫", "Total Bookings", lblTotalBookings = new JLabel());
        addStatCard(statsPanel, "✅", "Confirmed", lblConfirmedBookings = new JLabel());
        addStatCard(statsPanel, "💰", "Today Revenue", lblTodayRevenue = new JLabel());
        addStatCard(statsPanel, "📈", "Total Revenue", lblTotalRevenue = new JLabel());
        addStatCard(statsPanel, "📅", "Today Bookings", lblTodayBookings = new JLabel());
        addStatCard(statsPanel, "⭐", "Success Rate", lblSuccessRate = new JLabel());

        content.add(statsPanel,"Center");

        // Button Panel
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER,15,10));
        btnPanel.setBackground(B);

        btnRefresh = createButton("🔄 Refresh", new Color(52,152,219));
        btnRefresh.addActionListener(e->loadReport());

        btnPrint = createButton("🖨️ Print Report", new Color(46,204,113));
        btnPrint.addActionListener(e->printReport());

        btnExport = createButton("📋 Export", P);
        btnExport.addActionListener(e->exportReport());

        btnPanel.add(btnRefresh);
        btnPanel.add(btnPrint);
        btnPanel.add(btnExport);

        content.add(btnPanel,"South");
        main.add(content,"Center");
        setContentPane(main);

        loadReport();
        setVisible(true);
    }

    private void addStatCard(JPanel parent, String icon, String label, JLabel valueLabel) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card,BoxLayout.Y_AXIS));
        card.setBackground(C);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(60,60,70)),
                BorderFactory.createEmptyBorder(15,10,15,10)
        ));

        JLabel iconLbl = new JLabel(icon);
        iconLbl.setFont(new Font("Arial",Font.PLAIN,28));
        iconLbl.setAlignmentX(CENTER_ALIGNMENT);

        JLabel labelLbl = new JLabel(label);
        labelLbl.setFont(new Font("Arial",Font.PLAIN,11));
        labelLbl.setForeground(new Color(150,150,150));
        labelLbl.setAlignmentX(CENTER_ALIGNMENT);

        valueLabel.setFont(new Font("Arial",Font.BOLD,18));
        valueLabel.setForeground(P);
        valueLabel.setAlignmentX(CENTER_ALIGNMENT);

        card.add(iconLbl);
        card.add(Box.createVerticalStrut(8));
        card.add(labelLbl);
        card.add(Box.createVerticalStrut(5));
        card.add(valueLabel);

        parent.add(card);
    }

    private void loadReport() {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("EEEE, MMMM dd, yyyy");
            lblDate.setText("📅 " + sdf.format(new Date()));

            lblTotalMembers.setText(String.valueOf(rc.getTotalMembers()));
            lblTotalMovies.setText(String.valueOf(rc.getTotalMovies()));
            lblTotalTheaters.setText(String.valueOf(rc.getTotalTheaters()));
            lblTotalShows.setText(String.valueOf(rc.getTotalShows()));
            lblTotalBookings.setText(String.valueOf(rc.getTotalBookings()));
            lblConfirmedBookings.setText(String.valueOf(rc.getConfirmedBookings()));
            lblTotalRevenue.setText(rc.formatCurrency(rc.getTotalRevenue()));
            lblTodayRevenue.setText(rc.formatCurrency(rc.getTodayRevenue()));
            lblTodayBookings.setText(String.valueOf(rc.getTodayBookings()));
            lblSuccessRate.setText(String.format("%.1f%%", rc.getBookingSuccessRate()));

            JOptionPane.showMessageDialog(this, "Report refreshed successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading report: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void printReport() {
        StringBuilder report = new StringBuilder();
        report.append("========================================\n");
        report.append("         POPCORN CINEMA REPORT          \n");
        report.append("========================================\n\n");
        report.append("Date: ").append(lblDate.getText()).append("\n\n");
        report.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
        report.append("SYSTEM STATISTICS\n");
        report.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
        report.append("Total Users      : ").append(lblTotalMembers.getText()).append("\n");
        report.append("Total Movies     : ").append(lblTotalMovies.getText()).append("\n");
        report.append("Total Theaters   : ").append(lblTotalTheaters.getText()).append("\n");
        report.append("Active Shows     : ").append(lblTotalShows.getText()).append("\n\n");
        report.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
        report.append("BOOKING STATISTICS\n");
        report.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
        report.append("Total Bookings   : ").append(lblTotalBookings.getText()).append("\n");
        report.append("Confirmed        : ").append(lblConfirmedBookings.getText()).append("\n");
        report.append("Today Bookings   : ").append(lblTodayBookings.getText()).append("\n");
        report.append("Success Rate     : ").append(lblSuccessRate.getText()).append("\n\n");
        report.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
        report.append("REVENUE STATISTICS\n");
        report.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
        report.append("Today Revenue    : ").append(lblTodayRevenue.getText()).append("\n");
        report.append("Total Revenue    : ").append(lblTotalRevenue.getText()).append("\n");
        report.append("========================================\n");

        JTextArea area = new JTextArea(report.toString());
        try {
            area.print();
        } catch (PrinterException e) {
            JOptionPane.showMessageDialog(this, "Print error: " + e.getMessage());
        }
    }

    private void exportReport() {
        StringBuilder report = new StringBuilder();
        report.append("POPCORN CINEMA REPORT\n");
        report.append("Generated: ").append(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date())).append("\n\n");
        report.append("Total Users,").append(lblTotalMembers.getText()).append("\n");
        report.append("Total Movies,").append(lblTotalMovies.getText()).append("\n");
        report.append("Total Theaters,").append(lblTotalTheaters.getText()).append("\n");
        report.append("Active Shows,").append(lblTotalShows.getText()).append("\n");
        report.append("Total Bookings,").append(lblTotalBookings.getText()).append("\n");
        report.append("Confirmed Bookings,").append(lblConfirmedBookings.getText()).append("\n");
        report.append("Today Bookings,").append(lblTodayBookings.getText()).append("\n");
        report.append("Total Revenue,").append(lblTotalRevenue.getText()).append("\n");
        report.append("Today Revenue,").append(lblTodayRevenue.getText()).append("\n");
        report.append("Success Rate,").append(lblSuccessRate.getText()).append("\n");

        JOptionPane.showMessageDialog(this, "Report copied to clipboard!\nYou can paste into Excel.", "Export", JOptionPane.INFORMATION_MESSAGE);
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new java.awt.datatransfer.StringSelection(report.toString()), null);
    }

    private JButton createButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setBackground(bg);
        btn.setForeground(W);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(130, 40));
        return btn;
    }
}
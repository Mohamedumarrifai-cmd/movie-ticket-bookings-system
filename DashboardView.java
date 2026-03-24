package view;

import controller.MovieController;
import model.Movie;
import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.List;
import java.io.File;

public class DashboardView extends JFrame {
    private MovieController mc = new MovieController();

    // UI Colors
    private Color P = new Color(230, 70, 70); // Primary Red Color
    private Color B = new Color(20, 20, 30);  // Background Dark
    private Color C = new Color(30, 30, 40);  // Card Color
    private Color W = Color.WHITE;

    public DashboardView() {
        setTitle("Popcorn - Movie Ticket Booking");
        setSize(1250, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(B);

        // --- Header / Title Bar ---
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(B);
        bar.setBorder(BorderFactory.createEmptyBorder(15, 30, 15, 30));

        JLabel logo = new JLabel("🍿 POPCORN");
        logo.setFont(new Font("Arial", Font.BOLD, 26));
        logo.setForeground(P);

        JPanel profile = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        profile.setBackground(B);

        JButton adminBtn = new JButton("👑 Admin");
        adminBtn.setForeground(P);
        adminBtn.setBackground(B);
        adminBtn.setBorderPainted(false);
        adminBtn.setFocusPainted(false);
        adminBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        adminBtn.addActionListener(e -> { new AdminLoginView(); dispose(); });

        profile.add(adminBtn);
        profile.add(iconBtn("👤", "Profile"));
        profile.add(iconBtn("🚪", "Logout"));

        bar.add(logo, BorderLayout.WEST);
        bar.add(profile, BorderLayout.EAST);
        main.add(bar, BorderLayout.NORTH);

        // --- Main Content Area ---
        JPanel content = new JPanel(new BorderLayout(0, 25));
        content.setBackground(B);
        content.setBorder(BorderFactory.createEmptyBorder(10, 30, 30, 30));

        // 1. Hero Section (Avatar Card)
        content.add(createHeroSection(), BorderLayout.NORTH);

        // 2. Movie Grid (Scrollable)
        JPanel grid = new JPanel(new GridLayout(0, 4, 25, 25));
        grid.setBackground(B);
        List<Movie> movies = mc.getAllMovies();

        for (Movie m : movies) {
            grid.add(createMovieCard(m));
        }

        JScrollPane sp = new JScrollPane(grid);
        sp.setBackground(B);
        sp.getViewport().setBackground(B);
        sp.setBorder(null);
        sp.getVerticalScrollBar().setUnitIncrement(20);

        JPanel gridContainer = new JPanel(new BorderLayout());
        gridContainer.setBackground(B);
        gridContainer.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(60, 60, 70)),
                " NOW SHOWING ", TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 18), W));

        gridContainer.add(sp, BorderLayout.CENTER);
        content.add(gridContainer, BorderLayout.CENTER);

        main.add(content, BorderLayout.CENTER);
        setContentPane(main);
        setVisible(true);
    }

    // --- Hero Section (Avatar Card) ---
    private JPanel createHeroSection() {
        JPanel hero = new JPanel(new BorderLayout(30, 10));
        hero.setBackground(C);
        hero.setBorder(BorderFactory.createEmptyBorder(25, 40, 25, 40));

        JPanel left = new JPanel();
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.setBackground(C);

        JLabel title = new JLabel("AVATAR: The Way of Water");
        title.setFont(new Font("Arial", Font.BOLD, 32));
        title.setForeground(W);

        JLabel info = new JLabel("Adventure, Sci-Fi | 192 mins | Starting from RS: 500");
        info.setForeground(Color.LIGHT_GRAY);
        info.setFont(new Font("Arial", Font.PLAIN, 16));

        // ✅ RED HERO BUTTON
        JButton bookBtn = new JButton("BOOK NOW");
        bookBtn.setBackground(P);
        bookBtn.setForeground(W);
        bookBtn.setFont(new Font("Arial", Font.BOLD, 14));
        bookBtn.setFocusPainted(false);
        bookBtn.setBorderPainted(false);
        bookBtn.setContentAreaFilled(false);
        bookBtn.setOpaque(true);
        bookBtn.setPreferredSize(new Dimension(150, 45));
        bookBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        left.add(title);
        left.add(Box.createVerticalStrut(10));
        left.add(info);
        left.add(Box.createVerticalStrut(25));
        left.add(bookBtn);

        JLabel heroImage = new JLabel();
        heroImage.setPreferredSize(new Dimension(350, 200));

        // Try loading avatar image
        File imgFile = new File("resources/images/avator.jpg");
        if (imgFile.exists()) {
            ImageIcon icon = new ImageIcon(imgFile.getAbsolutePath());
            Image img = icon.getImage().getScaledInstance(350, 200, Image.SCALE_SMOOTH);
            heroImage.setIcon(new ImageIcon(img));
        } else {
            heroImage.setText("<html><font size='6' color='white'>🎬 AVATAR</font></html>");
        }

        hero.add(left, BorderLayout.CENTER);
        hero.add(heroImage, BorderLayout.EAST);
        return hero;
    }

    // --- Dynamic Movie Card ---
    private JPanel createMovieCard(Movie m) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(C);
        card.setPreferredSize(new Dimension(220, 350));

        // Poster Area
        JLabel posterArea = new JLabel();
        posterArea.setPreferredSize(new Dimension(220, 220));
        posterArea.setOpaque(true);
        posterArea.setBackground(new Color(45, 45, 60));
        posterArea.setHorizontalAlignment(SwingConstants.CENTER);

        boolean success = false;
        String path = m.getImagePath();
        if (path != null && !path.isEmpty()) {
            File f = new File(path);
            if (!f.exists()) f = new File("resources/images/" + new File(path).getName());
            if (f.exists()) {
                ImageIcon icon = new ImageIcon(f.getAbsolutePath());
                Image img = icon.getImage().getScaledInstance(220, 220, Image.SCALE_SMOOTH);
                posterArea.setIcon(new ImageIcon(img));
                success = true;
            }
        }

        // Display text if image fails
        if (!success) {
            String htmlText = "<html><center><font size='5' color='white'><b>" + m.getTitle().toUpperCase() + "</b></font><br>"
                    + "<font size='3' color='#AAAAAA'>" + m.getDuration() + "</font></center></html>";
            posterArea.setText(htmlText);
        }

        // Bottom Info Panel
        JPanel bottom = new JPanel(new BorderLayout(5, 8));
        bottom.setBackground(C);
        bottom.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JLabel titleLabel = new JLabel(m.getTitle());
        titleLabel.setForeground(W);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));

        // ✅ RED CARD BUTTON
        JButton bookBtn = new JButton("BOOK NOW");
        bookBtn.setBackground(P);
        bookBtn.setForeground(W);
        bookBtn.setFont(new Font("Arial", Font.BOLD, 12));
        bookBtn.setFocusPainted(false);
        bookBtn.setBorderPainted(false);
        bookBtn.setContentAreaFilled(false);
        bookBtn.setOpaque(true);
        bookBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        bookBtn.addActionListener(e -> { new MovieDetailView(m.getMovieId()); dispose(); });

        bottom.add(titleLabel, BorderLayout.NORTH);
        bottom.add(bookBtn, BorderLayout.SOUTH);

        card.add(posterArea, BorderLayout.CENTER);
        card.add(bottom, BorderLayout.SOUTH);

        return card;
    }

    private JButton iconBtn(String i, String tip) {
        JButton b = new JButton(i);
        b.setToolTipText(tip);
        b.setForeground(W);
        b.setBackground(B);
        b.setBorderPainted(false);
        b.setFocusPainted(false);
        b.setFont(new Font("Arial", Font.PLAIN, 18));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }
}
package view;

import controller.MovieController;
import controller.TheaterController;
import model.Movie;
import model.Theater;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MovieListView extends JFrame {

    private MovieController movieController;
    private TheaterController theaterController;
    private JComboBox<String> theaterCombo;
    private JList<String> movieList;
    private List<Movie> movies;

    public MovieListView() {
        movieController = new MovieController();
        theaterController = new TheaterController();
        initComponents();
    }

    private void initComponents() {
        setTitle("Select Movie & Theater");
        setSize(500, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.add(new JLabel("Select Theater:"));

        theaterCombo = new JComboBox<>();
        loadTheaters();
        topPanel.add(theaterCombo);

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBorder(BorderFactory.createTitledBorder("Now Showing"));

        DefaultListModel<String> listModel = new DefaultListModel<>();
        movieList = new JList<>(listModel);
        loadMovies();

        JScrollPane scrollPane = new JScrollPane(movieList);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        JButton selectBtn = new JButton("Select Movie & Continue");
        selectBtn.setBackground(new Color(230, 70, 70));
        selectBtn.setForeground(Color.WHITE);
        selectBtn.setBorderPainted(false);
        selectBtn.setFocusPainted(false);
        selectBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        selectBtn.addActionListener(e -> selectMovieAndTheater());

        JButton cancelBtn = new JButton("Cancel");
        cancelBtn.setBackground(new Color(100, 100, 100));
        cancelBtn.setForeground(Color.WHITE);
        cancelBtn.setBorderPainted(false);
        cancelBtn.setFocusPainted(false);
        cancelBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        cancelBtn.addActionListener(e -> {
            new DashboardView();
            dispose();
        });

        bottomPanel.add(selectBtn);
        bottomPanel.add(cancelBtn);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        JLabel priceInfo = new JLabel("💰 Ticket Price: RS:250 onwards per seat");
        priceInfo.setFont(new Font("Arial", Font.PLAIN, 11));
        priceInfo.setForeground(new Color(150, 150, 150));
        priceInfo.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(priceInfo, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }

    private void loadTheaters() {
        List<Theater> theaters = theaterController.getAllTheaters();
        theaterCombo.removeAllItems();
        theaterCombo.addItem("Select Theater");
        for (Theater theater : theaters) {
            theaterCombo.addItem(theater.getName() + " - " + theater.getLocation());
        }
    }

    private void loadMovies() {
        movies = movieController.getAllMovies();
        DefaultListModel<String> model = (DefaultListModel<String>) movieList.getModel();
        model.clear();

        for (Movie movie : movies) {
            model.addElement("🎬 " + movie.getTitle() + " (" + movie.getDuration() + ") - RS:250");
        }
    }

    private void selectMovieAndTheater() {
        if (theaterCombo.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(this,
                    "Please select a theater",
                    "No Theater Selected",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int selectedIndex = movieList.getSelectedIndex();
        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a movie",
                    "No Movie Selected",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        Movie selectedMovie = movies.get(selectedIndex);
        String theaterInfo = (String) theaterCombo.getSelectedItem();
        String theaterName = theaterInfo.split(" - ")[0];

        new SeatSelectionView(selectedMovie.getMovieId(), selectedMovie.getMovieId(), theaterName);
        dispose();
    }
}
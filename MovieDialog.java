package view;

import model.Movie;
import javax.swing.*;
import java.awt.*;
import java.io.File;

public class MovieDialog extends JDialog {
    public MovieDialog(AdminDashboardView parent, String mode, Movie movie) {
        super(parent, mode + " Movie", true);
        // Implement your movie form here
        // Include fields for title, release date, duration, and image selection
    }
}
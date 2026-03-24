package view;

import model.Show;
import javax.swing.*;
import java.awt.*;

public class ShowDialog extends JDialog {
    public ShowDialog(AdminDashboardView parent, String mode, Show show) {
        super(parent, mode + " Show", true);
        // Implement your show form here
        // Include fields for movie selection, theater selection, date, and time
    }
}
package controller;

import dao.ReportDAO;
import java.text.NumberFormat;
import java.util.Locale;

public class ReportController {
    private ReportDAO dao = new ReportDAO();

    public int getTotalMembers() {
        return dao.getTotalMembers();
    }

    public int getTotalMovies() {
        return dao.getTotalMovies();
    }

    public int getTotalTheaters() {
        return dao.getTotalTheaters();
    }

    public int getTotalShows() {
        return dao.getTotalShows();
    }

    public int getTotalBookings() {
        return dao.getTotalBookings();
    }

    public int getConfirmedBookings() {
        return dao.getConfirmedBookings();
    }

    public double getTotalRevenue() {
        return dao.getTotalRevenue();
    }

    public double getTodayRevenue() {
        return dao.getTodayRevenue();
    }

    public int getTodayBookings() {
        return dao.getTodayBookings();
    }

    public String formatCurrency(double amount) {
        NumberFormat formatter = NumberFormat.getCurrencyInstance(new Locale("en", "LK"));
        return formatter.format(amount);
    }

    public double getBookingSuccessRate() {
        int total = getTotalBookings();
        int confirmed = getConfirmedBookings();
        if (total == 0) return 0;
        return (confirmed * 100.0) / total;
    }
}
package controller;

import model.Seat;
import model.SeatDB;
import java.util.List;

public class SeatController {
    private SeatDB seatDAO;

    public SeatController() {
        seatDAO = new SeatDB();
    }

    public List<Seat> getSeatLayout(int theaterId) {
        return seatDAO.getSeatsByTheater(theaterId);
    }

    public boolean validateSeatSelection(List<String> selectedSeats, int showId) {
        List<String> bookedSeats = seatDAO.getBookedSeats(showId);

        for (String seat : selectedSeats) {
            if (bookedSeats.contains(seat)) {
                return false; // Seat already booked
            }
        }
        return true;
    }

    public double calculateTotalAmount(List<String> selectedSeats, double basePrice) {
        return selectedSeats.size() * basePrice;
    }
}
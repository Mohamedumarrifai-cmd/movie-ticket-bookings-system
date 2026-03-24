package controller;

import model.*;
import java.sql.Timestamp;
import java.util.List;

public class BookingController {
    private BookingDB bookingDAO;
    private SeatDB seatDAO;
    private ShowDB showDAO;

    public BookingController() {
        bookingDAO = new BookingDB();
        seatDAO = new SeatDB();
        showDAO = new ShowDB();
    }

    public boolean bookSeats(int userId, int showId, List<String> selectedSeats, double totalAmount) {
        try {
            // Check if seats are still available
            List<String> bookedSeats = seatDAO.getBookedSeats(showId);
            for (String seat : selectedSeats) {
                if (bookedSeats.contains(seat)) {
                    return false; // Seat already booked
                }
            }

            // Create booking
            Booking booking = new Booking();
            booking.setUserId(userId);
            booking.setShowId(showId);
            booking.setBookingDate(new Timestamp(System.currentTimeMillis()));
            booking.setTotalAmount(totalAmount);
            booking.setBookingStatus("PENDING");

            int bookingId = bookingDAO.createBooking(booking);

            if (bookingId > 0) {
                // Add booked seats
                boolean seatsAdded = seatDAO.addBookedSeats(bookingId, showId, selectedSeats);
                if (seatsAdded) {
                    return true;
                }
            }
            return false;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<Booking> getUserBookings(int userId) {
        return bookingDAO.getBookingsByUser(userId);
    }

    public boolean cancelBooking(int bookingId) {
        return bookingDAO.updateBookingStatus(bookingId, "CANCELLED");
    }

    public List<String> getBookedSeats(int showId) {
        return seatDAO.getBookedSeats(showId);
    }

    public Booking getBookingDetails(int bookingId) {
        return bookingDAO.getBookingById(bookingId);
    }
}
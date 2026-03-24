package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SeatDB {

    public List<Seat> getSeatsByTheater(int theaterId) {
        List<Seat> seats = new ArrayList<>();
        String sql = "SELECT * FROM seat WHERE theatreid = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, theaterId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Seat seat = new Seat(
                        rs.getInt("seatid"),
                        rs.getInt("theatreid"),
                        rs.getString("seatnumber")
                );
                seats.add(seat);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return seats;
    }

    public List<String> getBookedSeats(int showId) {
        List<String> bookedSeats = new ArrayList<>();
        String sql = "SELECT seat_number FROM booked_seats WHERE show_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, showId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                bookedSeats.add(rs.getString("seat_number"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return bookedSeats;
    }

    public boolean addBookedSeats(int bookingId, int showId, List<String> seats) {
        String sql = "INSERT INTO booked_seats(booking_id, show_id, seat_number) VALUES(?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            for (String seat : seats) {
                ps.setInt(1, bookingId);
                ps.setInt(2, showId);
                ps.setString(3, seat);
                ps.addBatch();
            }

            int[] results = ps.executeBatch();
            System.out.println("Added " + results.length + " seats to booking ID: " + bookingId);
            return results.length > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean removeBookedSeats(int bookingId) {
        String sql = "DELETE FROM booked_seats WHERE booking_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, bookingId);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
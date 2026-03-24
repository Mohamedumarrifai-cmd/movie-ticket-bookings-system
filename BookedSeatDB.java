package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookedSeatDB {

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
            return results.length > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<String> getBookedSeatsByShow(int showId) {
        List<String> seats = new ArrayList<>();
        String sql = "SELECT seat_number FROM booked_seats WHERE show_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, showId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                seats.add(rs.getString("seat_number"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return seats;
    }
}
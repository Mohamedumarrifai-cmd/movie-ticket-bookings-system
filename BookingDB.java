package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookingDB {

    public int createBooking(Booking booking) {
        String sql = "INSERT INTO bookings(userid, showid, booking_date, total_amount, booking_status) " +
                "VALUES(?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, booking.getUserId());
            ps.setInt(2, booking.getShowId());
            ps.setTimestamp(3, booking.getBookingDate());
            ps.setDouble(4, booking.getTotalAmount());
            ps.setString(5, booking.getBookingStatus());

            int affectedRows = ps.executeUpdate();

            if (affectedRows > 0) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    public List<Booking> getBookingsByUser(int userId) {
        List<Booking> bookings = new ArrayList<>();
        String sql = "SELECT b.bookingid, b.userid, b.showid, b.booking_date, b.total_amount, b.booking_status " +
                "FROM bookings b " +
                "WHERE b.userid = ? " +
                "ORDER BY b.booking_date DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Booking booking = new Booking();
                booking.setBookingId(rs.getInt("bookingid"));
                booking.setUserId(rs.getInt("userid"));
                booking.setShowId(rs.getInt("showid"));
                booking.setBookingDate(rs.getTimestamp("booking_date"));
                booking.setTotalAmount(rs.getDouble("total_amount"));
                booking.setBookingStatus(rs.getString("booking_status"));
                bookings.add(booking);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return bookings;
    }

    public boolean updateBookingStatus(int bookingId, String status) {
        String sql = "UPDATE bookings SET booking_status = ? WHERE bookingid = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, bookingId);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Booking getBookingById(int bookingId) {
        String sql = "SELECT b.bookingid, b.userid, b.showid, b.booking_date, b.total_amount, b.booking_status, " +
                "s.show_time, s.show_date, m.title as movie_title, t.name as theater_name " +
                "FROM bookings b " +
                "JOIN shows s ON b.showid = s.showid " +
                "JOIN movies m ON s.movieid = m.movieid " +
                "JOIN theaters t ON s.theaterid = t.theaterid " +
                "WHERE b.bookingid = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, bookingId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Booking booking = new Booking();
                booking.setBookingId(rs.getInt("bookingid"));
                booking.setUserId(rs.getInt("userid"));
                booking.setShowId(rs.getInt("showid"));
                booking.setBookingDate(rs.getTimestamp("booking_date"));
                booking.setTotalAmount(rs.getDouble("total_amount"));
                booking.setBookingStatus(rs.getString("booking_status"));
                return booking;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Booking> getAllBookings() {
        List<Booking> bookings = new ArrayList<>();
        String sql = "SELECT b.bookingid, b.userid, b.showid, b.booking_date, b.total_amount, b.booking_status, " +
                "u.name as user_name " +
                "FROM bookings b " +
                "JOIN users u ON b.userid = u.userid " +
                "ORDER BY b.booking_date DESC";

        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Booking booking = new Booking();
                booking.setBookingId(rs.getInt("bookingid"));
                booking.setUserId(rs.getInt("userid"));
                booking.setShowId(rs.getInt("showid"));
                booking.setBookingDate(rs.getTimestamp("booking_date"));
                booking.setTotalAmount(rs.getDouble("total_amount"));
                booking.setBookingStatus(rs.getString("booking_status"));
                bookings.add(booking);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return bookings;
    }
}
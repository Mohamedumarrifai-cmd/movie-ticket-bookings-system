package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ShowDB {

    public Show getShowById(int showId) {
        String sql = "SELECT * FROM shows WHERE showid = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, showId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Show show = new Show();
                show.setShowId(rs.getInt("showid"));
                show.setMovieId(rs.getInt("movieid"));
                show.setTheaterId(rs.getInt("theaterid"));
                show.setShowTime(rs.getTimestamp("show_time"));
                show.setShowDate(rs.getString("show_date"));
                return show;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Show> getAllShows() {
        List<Show> shows = new ArrayList<>();
        String sql = "SELECT * FROM shows ORDER BY show_date DESC, show_time";

        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Show show = new Show();
                show.setShowId(rs.getInt("showid"));
                show.setMovieId(rs.getInt("movieid"));
                show.setTheaterId(rs.getInt("theaterid"));
                show.setShowTime(rs.getTimestamp("show_time"));
                show.setShowDate(rs.getString("show_date"));
                shows.add(show);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return shows;
    }

    public List<Show> getShowsByMovieAndDate(int movieId, String showDate) {
        List<Show> shows = new ArrayList<>();
        String sql = "SELECT * FROM shows WHERE movieid = ? AND show_date = ? ORDER BY show_time";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, movieId);
            ps.setString(2, showDate);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Show show = new Show();
                show.setShowId(rs.getInt("showid"));
                show.setMovieId(rs.getInt("movieid"));
                show.setTheaterId(rs.getInt("theaterid"));
                show.setShowTime(rs.getTimestamp("show_time"));
                show.setShowDate(rs.getString("show_date"));
                shows.add(show);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return shows;
    }

    public List<Show> getShowsByTheaterAndDate(int theaterId, String showDate) {
        List<Show> shows = new ArrayList<>();
        String sql = "SELECT s.*, m.title FROM shows s " +
                "JOIN movies m ON s.movieid = m.movieid " +
                "WHERE s.theaterid = ? AND s.show_date = ? " +
                "ORDER BY s.show_time";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, theaterId);
            ps.setString(2, showDate);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Show show = new Show();
                show.setShowId(rs.getInt("showid"));
                show.setMovieId(rs.getInt("movieid"));
                show.setTheaterId(rs.getInt("theaterid"));
                show.setShowTime(rs.getTimestamp("show_time"));
                show.setShowDate(rs.getString("show_date"));
                shows.add(show);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return shows;
    }

    public boolean addShow(Show show) {
        String sql = "INSERT INTO shows(movieid, theaterid, show_time, show_date) VALUES(?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, show.getMovieId());
            ps.setInt(2, show.getTheaterId());
            ps.setTimestamp(3, show.getShowTime());
            ps.setString(4, show.getShowDate());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateShow(Show show) {
        String sql = "UPDATE shows SET movieid = ?, theaterid = ?, show_time = ?, show_date = ? WHERE showid = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, show.getMovieId());
            ps.setInt(2, show.getTheaterId());
            ps.setTimestamp(3, show.getShowTime());
            ps.setString(4, show.getShowDate());
            ps.setInt(5, show.getShowId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteShow(int showId) {
        String sql = "DELETE FROM shows WHERE showid = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, showId);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
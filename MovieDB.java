package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MovieDB {

    public List<Movie> getAllMovies() {
        List<Movie> movies = new ArrayList<>();
        String sql = "SELECT * FROM movies ORDER BY release_date DESC";

        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Movie movie = new Movie();
                movie.setMovieId(rs.getInt("movieid"));
                movie.setTitle(rs.getString("title"));
                movie.setReleaseDate(rs.getString("release_date"));
                movie.setDuration(rs.getString("duration"));
                movies.add(movie);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return movies;
    }

    public Movie getMovieById(int movieId) {
        String sql = "SELECT * FROM movies WHERE movieid = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, movieId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Movie movie = new Movie();
                movie.setMovieId(rs.getInt("movieid"));
                movie.setTitle(rs.getString("title"));
                movie.setReleaseDate(rs.getString("release_date"));
                movie.setDuration(rs.getString("duration"));
                return movie;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean addMovie(Movie movie) {
        String sql = "INSERT INTO movies(title, release_date, duration) VALUES(?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, movie.getTitle());
            ps.setString(2, movie.getReleaseDate());
            ps.setString(3, movie.getDuration());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateMovie(Movie movie) {
        String sql = "UPDATE movies SET title = ?, release_date = ?, duration = ? WHERE movieid = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, movie.getTitle());
            ps.setString(2, movie.getReleaseDate());
            ps.setString(3, movie.getDuration());
            ps.setInt(4, movie.getMovieId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteMovie(int movieId) {
        String deleteBookedSeats = "DELETE FROM booked_seats WHERE show_id IN (SELECT showid FROM shows WHERE movieid = ?)";
        String deleteBookings = "DELETE FROM bookings WHERE showid IN (SELECT showid FROM shows WHERE movieid = ?)";
        String deleteShows = "DELETE FROM shows WHERE movieid = ?";
        String deleteMovie = "DELETE FROM movies WHERE movieid = ?";

        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);

            try (PreparedStatement ps = conn.prepareStatement(deleteBookedSeats)) {
                ps.setInt(1, movieId);
                ps.executeUpdate();
            }

            try (PreparedStatement ps = conn.prepareStatement(deleteBookings)) {
                ps.setInt(1, movieId);
                ps.executeUpdate();
            }

            try (PreparedStatement ps = conn.prepareStatement(deleteShows)) {
                ps.setInt(1, movieId);
                ps.executeUpdate();
            }

            try (PreparedStatement ps = conn.prepareStatement(deleteMovie)) {
                ps.setInt(1, movieId);
                int result = ps.executeUpdate();
                conn.commit();
                return result > 0;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
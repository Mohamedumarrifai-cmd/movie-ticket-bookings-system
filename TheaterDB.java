package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TheaterDB {

    public List<Theater> getAllTheaters() {
        List<Theater> theaters = new ArrayList<>();
        String sql = "SELECT * FROM theaters ORDER BY name";

        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Theater theater = new Theater();
                theater.setTheaterId(rs.getInt("theaterid"));
                theater.setName(rs.getString("name"));
                theater.setLocation(rs.getString("location"));
                theaters.add(theater);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return theaters;
    }

    public Theater getTheaterById(int theaterId) {
        String sql = "SELECT * FROM theaters WHERE theaterid = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, theaterId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Theater theater = new Theater();
                theater.setTheaterId(rs.getInt("theaterid"));
                theater.setName(rs.getString("name"));
                theater.setLocation(rs.getString("location"));
                return theater;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
package com.gdsc.dao;

import com.gdsc.db.DatabaseConnection;
import com.gdsc.model.Workshop;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class WorkshopDAO {

    public List<Workshop> getAllWorkshops() {
        List<Workshop> list = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM workshops")) {

            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public void addWorkshop(Workshop w) {
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement("INSERT INTO workshops (title, speaker, workshop_date) VALUES (?, ?, ?)")) {
             
            pstmt.setString(1, w.getTitle());
            pstmt.setString(2, w.getSpeaker());
            pstmt.setString(3, w.getDate());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean updateWorkshop(Workshop w) {
        StringBuilder query = new StringBuilder("UPDATE workshops SET id=id");
        if (w.getTitle() != null && !w.getTitle().isEmpty()) query.append(", title=?");
        if (w.getSpeaker() != null && !w.getSpeaker().isEmpty()) query.append(", speaker=?");
        if (w.getDate() != null && !w.getDate().isEmpty()) query.append(", workshop_date=?");
        query.append(" WHERE id=?");

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query.toString())) {
             
            int index = 1;
            if (w.getTitle() != null && !w.getTitle().isEmpty()) pstmt.setString(index++, w.getTitle());
            if (w.getSpeaker() != null && !w.getSpeaker().isEmpty()) pstmt.setString(index++, w.getSpeaker());
            if (w.getDate() != null && !w.getDate().isEmpty()) pstmt.setString(index++, w.getDate());
            pstmt.setInt(index, w.getId());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteWorkshop(int id) {
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement("DELETE FROM workshops WHERE id=?")) {
            
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<Workshop> searchWorkshops(String query) {
        List<Workshop> list = new ArrayList<>();
        String likeQuery = "%" + query + "%";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM workshops WHERE title LIKE ? OR speaker LIKE ?")) {
            
            pstmt.setString(1, likeQuery);
            pstmt.setString(2, likeQuery);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    private Workshop mapRow(ResultSet rs) throws SQLException {
        return new Workshop(
            rs.getInt("id"),
            rs.getString("title"),
            rs.getString("speaker"),
            rs.getString("workshop_date")
        );
    }
}

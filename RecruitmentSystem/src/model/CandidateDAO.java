package model;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CandidateDAO {
    
    // CREATE
    public boolean addCandidate(CandidateModel candidate) {
        String sql = "INSERT INTO recruit (nama, path, writing, coding, interview, score, status) VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, candidate.getName());
            pstmt.setString(2, candidate.getPath());
            pstmt.setDouble(3, candidate.getWritingScore());
            pstmt.setDouble(4, candidate.getCodingScore());
            pstmt.setDouble(5, candidate.getInterviewScore());
            pstmt.setDouble(6, candidate.getFinalScore());
            pstmt.setString(7, candidate.getStatus());
            
            int affected = pstmt.executeUpdate();
            if (affected > 0) {
                ResultSet rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    candidate.setId(rs.getInt(1));
                }
                rs.close();
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    // READ ALL
    public List<CandidateModel> getAllCandidates() {
        List<CandidateModel> list = new ArrayList<>();
        String sql = "SELECT * FROM recruit ORDER BY id DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                CandidateModel candidate = new CandidateModel(
                    rs.getInt("id"),
                    rs.getString("nama"),
                    rs.getString("path"),
                    rs.getDouble("writing"),
                    rs.getDouble("coding"),
                    rs.getDouble("interview"),
                    rs.getDouble("score"),
                    rs.getString("status")
                );
                list.add(candidate);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    
    // READ ONE
    public CandidateModel getCandidateById(int id) {
        String sql = "SELECT * FROM recruit WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new CandidateModel(
                    rs.getInt("id"),
                    rs.getString("nama"),
                    rs.getString("path"),
                    rs.getDouble("writing"),
                    rs.getDouble("coding"),
                    rs.getDouble("interview"),
                    rs.getDouble("score"),
                    rs.getString("status")
                );
            }
            rs.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    // UPDATE
    public boolean updateCandidate(int id, CandidateModel candidate) {
        String sql = "UPDATE recruit SET nama=?, path=?, writing=?, coding=?, interview=?, score=?, status=? WHERE id=?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, candidate.getName());
            pstmt.setString(2, candidate.getPath());
            pstmt.setDouble(3, candidate.getWritingScore());
            pstmt.setDouble(4, candidate.getCodingScore());
            pstmt.setDouble(5, candidate.getInterviewScore());
            pstmt.setDouble(6, candidate.getFinalScore());
            pstmt.setString(7, candidate.getStatus());
            pstmt.setInt(8, id);
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    // DELETE
    public boolean deleteCandidate(int id) {
        String sql = "DELETE FROM recruit WHERE id=?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    // SEARCH
    public List<CandidateModel> searchCandidates(String keyword) {
        List<CandidateModel> list = new ArrayList<>();
        String sql = "SELECT * FROM recruit WHERE nama LIKE ? ORDER BY id DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, "%" + keyword + "%");
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                list.add(new CandidateModel(
                    rs.getInt("id"),
                    rs.getString("nama"),
                    rs.getString("path"),
                    rs.getDouble("writing"),
                    rs.getDouble("coding"),
                    rs.getDouble("interview"),
                    rs.getDouble("score"),
                    rs.getString("status")
                ));
            }
            rs.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    
    // GET TOTAL COUNT
    public int getTotalCount() {
        String sql = "SELECT COUNT(*) as total FROM recruit";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getInt("total");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
}
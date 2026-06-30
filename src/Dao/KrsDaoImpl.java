/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;
import Model.Course;
import Model.KRS;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import util.DBConnection;

/**
 *
 * @author Ayudwi
 */
public class KrsDaoImpl {
    private final Connection conn;

    public KrsDaoImpl() {
        this.conn = DBConnection.getConnection();
    }

    public boolean insertKRS(int studentID, int courseID, double score, int semester) {
        String sql = "INSERT INTO krs (student_id, course_id, score, semester) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studentID);
            ps.setInt(2, courseID);
            ps.setDouble(3, score);
            ps.setInt(4, semester);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error insertKRS: " + e.getMessage());
            return false;
        }
    }

    public List<KRS> getKRSByStudent(int studentID) {
        List<KRS> list = new ArrayList<>();
        String sql = "SELECT k.*, c.code, c.course_name, c.sks, c.semester "
                   + "FROM krs k JOIN courses c ON k.course_id = c.course_id "
                   + "WHERE k.student_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studentID);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Course course = new Course(
                    rs.getString("code"),
                    rs.getString("course_name"),
                    rs.getInt("sks"),
                    rs.getInt("semester")
                );
                KRS krs = new KRS(course, rs.getDouble("score"));
                list.add(krs);
            }
        } catch (SQLException e) {
            System.out.println("Error getKRSByStudent: " + e.getMessage());
        }
        return list;
    }

    public boolean deleteKRS(int krsID) {
        String sql = "DELETE FROM krs WHERE krs_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, krsID);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error deleteKRS: " + e.getMessage());
            return false;
        }
    }

    public boolean updateKRS(int krsID, double score) {
        String sql = "UPDATE krs SET score=? WHERE krs_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, score);
            ps.setInt(2, krsID);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error updateKRS: " + e.getMessage());
            return false;
        }
    }
    
}

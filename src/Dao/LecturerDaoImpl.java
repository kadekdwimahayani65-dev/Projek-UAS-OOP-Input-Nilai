/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;
import Model.Lecturer;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import util.DBConnection;

/**
 *
 * @author Ayudwi
 */
public class LecturerDaoImpl implements LecturerDao {
    private final Connection conn;

    public LecturerDaoImpl() {
        this.conn = DBConnection.getConnection();
    }

    @Override
    public boolean insertLecturer(Lecturer lecturer) {
        String sql = "INSERT INTO lecturers (card_id, name, nidn, expertise) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, lecturer.getIdCard());
            ps.setString(2, lecturer.getName());
            ps.setString(3, lecturer.getNidn());
            ps.setString(4, lecturer.getExpertise());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error insertLecturer: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Lecturer> getAllLecturers() {
        List<Lecturer> list = new ArrayList<>();
        String sql = "SELECT * FROM lecturers";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Lecturer l = new Lecturer(
                    rs.getString("card_id"),
                    rs.getString("name"),
                    rs.getString("nidn"),
                    rs.getString("expertise")
                );
                list.add(l);
            }
        } catch (SQLException e) {
            System.out.println("Error getAllLecturers: " + e.getMessage());
        }
        return list;
    }

    @Override
    public boolean updateLecturer(Lecturer lecturer) {
        String sql = "UPDATE lecturers SET name=?, expertise=? WHERE nidn=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, lecturer.getName());
            ps.setString(2, lecturer.getExpertise());
            ps.setString(3, lecturer.getNidn());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error updateLecturer: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean deleteLecturer(String nidn) {
        String sql = "DELETE FROM lecturers WHERE nidn=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nidn);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error deleteLecturer: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Lecturer getLecturerByNidn(String nidn) {
        String sql = "SELECT * FROM lecturers WHERE nidn=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nidn);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Lecturer(
                    rs.getString("card_id"),
                    rs.getString("name"),
                    rs.getString("nidn"),
                    rs.getString("expertise")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error getLecturerByNidn: " + e.getMessage());
        }
        return null;
    }
}
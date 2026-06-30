/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import Model.Student;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import util.DBConnection;

/**
 *
 * @author Ayudwi
 */
public class StudentDaoImpl implements StudentDao {
    private final Connection conn;

    public StudentDaoImpl() {
        this.conn = DBConnection.getConnection();
    }

    @Override
    public boolean insertStudent(Student student) {
        String sql = "INSERT INTO students (card_id, name, nim, study_program) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, student.getCardID());
            ps.setString(2, student.getName());
            ps.setString(3, student.getNim());
            ps.setString(4, student.getStudyProgram());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error insertStudent: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Student s = new Student(
                    rs.getString("card_id"),
                    rs.getString("name"),
                    rs.getString("nim"),
                    rs.getString("study_program")
                );
                s.setStudentID(rs.getInt("student_id"));
                list.add(s);
            }
        } catch (SQLException e) {
            System.out.println("Error getAllStudents: " + e.getMessage());
        }
        return list;
    }

    @Override
    public boolean updateStudent(Student student) {
        String sql = "UPDATE students SET name=?, nim=?, study_program=? WHERE student_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, student.getName());
            ps.setString(2, student.getNim());
            ps.setString(3, student.getStudyProgram());
            ps.setInt(4, student.getStudentID());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error updateStudent: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean deleteStudent(int studentID) {
        String sql = "DELETE FROM students WHERE student_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studentID);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error deleteStudent: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Student getStudentByNim(String nim) {
        String sql = "SELECT * FROM students WHERE nim=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nim);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Student s = new Student(
                    rs.getString("card_id"),
                    rs.getString("name"),
                    rs.getString("nim"),
                    rs.getString("study_program")
                );
                s.setStudentID(rs.getInt("student_id"));
                return s;
            }
        } catch (SQLException e) {
            System.out.println("Error getStudentByNim: " + e.getMessage());
        }
        return null;
    }

    @Override
    public Student getStudentByID(int studentID) {
        String sql = "SELECT * FROM students WHERE student_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studentID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Student s = new Student(
                    rs.getString("card_id"),
                    rs.getString("name"),
                    rs.getString("nim"),
                    rs.getString("study_program")
                );
                s.setStudentID(rs.getInt("student_id"));
                return s;
            }
        } catch (SQLException e) {
            System.out.println("Error getStudentByID: " + e.getMessage());
        }
        return null;
    }
    
}

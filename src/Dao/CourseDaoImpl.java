/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;
import Model.Course;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import util.DBConnection;

/**
 *
 * @author Ayudwi
 */
public class CourseDaoImpl implements CourseDao {

    private final Connection conn;

    public CourseDaoImpl() {
        this.conn = DBConnection.getConnection();
    }

    public boolean insertCourse(Course course) {
        String sql = "INSERT INTO courses (code, course_name, sks, semester) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, course.getCode());
            ps.setString(2, course.getCourseName());
            ps.setInt(3, course.getSKS());
            ps.setInt(4, course.getSemester());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error insertCourse: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Course> getAllCourses() {
        List<Course> list = new ArrayList<>();
        String sql = "SELECT * FROM courses";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Course c = new Course(
                    rs.getString("code"),
                    rs.getString("course_name"),
                    rs.getInt("sks"),
                    rs.getInt("semester")
                );
                list.add(c);
            }
        } catch (SQLException e) {
            System.out.println("Error getAllCourses: " + e.getMessage());
        }
        return list;
    }

    @Override
    public boolean updateCourse(Course course) {
        String sql = "UPDATE courses SET code=?, course_name=?, sks=?, semester=? WHERE course_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, course.getCode());
            ps.setString(2, course.getCourseName());
            ps.setInt(3, course.getSKS());
            ps.setInt(4, course.getSemester());
            ps.setInt(5, course.getCourseID());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error updateCourse: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean deleteCourse(int courseID) {
        String sql = "DELETE FROM courses WHERE course_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, courseID);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error deleteCourse: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Course getCourseByCode(String code) {
        String sql = "SELECT * FROM courses WHERE code=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, code);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Course(
                    rs.getString("code"),
                    rs.getString("course_name"),
                    rs.getInt("sks"),
                    rs.getInt("semester")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error getCourseByCode: " + e.getMessage());
        }
        return null;
    }

    @Override
    public Course getCourseByID(int courseID) {
        String sql = "SELECT * FROM courses WHERE course_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, courseID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Course(
                    rs.getString("code"),
                    rs.getString("course_name"),
                    rs.getInt("sks"),
                    rs.getInt("semester")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error getCourseByID: " + e.getMessage());
        }
        return null;
    }

    
}

   
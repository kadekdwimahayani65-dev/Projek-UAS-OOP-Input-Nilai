/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import Model.Course;
import java.util.List;

/**
 *
 * @author Ayudwi
 */
public interface CourseDao {
    boolean insertCourse(Course course);
    List<Course> getAllCourses();
    boolean updateCourse(Course course);
    boolean deleteCourse(int courseID);
    Course getCourseByCode(String code);
    Course getCourseByID(int courseID);
    
    
}

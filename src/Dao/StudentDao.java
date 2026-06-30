/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;
import Model.Student;
import java.util.List;

/**
 *
 * @author Ayudwi
 */
public interface StudentDao {
    boolean insertStudent(Student student);
    List<Student> getAllStudents();
    boolean updateStudent(Student student);
    boolean deleteStudent(int studentID);
    Student getStudentByNim(String nim);
    Student getStudentByID(int studentID);
}
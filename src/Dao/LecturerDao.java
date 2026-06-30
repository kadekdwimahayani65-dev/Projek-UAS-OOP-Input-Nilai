/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;
import Model.Lecturer;
import java.util.List;

/**
 *
 * @author Ayudwi
 */
public interface LecturerDao {
    boolean insertLecturer(Lecturer lecturer);
    List<Lecturer> getAllLecturers();
    boolean updateLecturer(Lecturer lecturer);
    boolean deleteLecturer(String nidn);
    Lecturer getLecturerByNidn(String nidn);
}

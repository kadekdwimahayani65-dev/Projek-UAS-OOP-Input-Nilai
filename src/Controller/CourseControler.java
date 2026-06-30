/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;
import Dao.CourseDao;
import Dao.CourseDaoImpl;
import Model.Course;
import java.util.List;


/**
 *
 * @author Ayudwi
 */
public class CourseControler {
   private final CourseDao courseDao;

    public CourseControler() {
        this.courseDao = (CourseDao) new CourseDaoImpl();
    }

    /**
     * Tambah matakuliah baru
     */
    public boolean tambah(String code, String courseName, int sks, int semester) {
        if (code == null || code.trim().isEmpty()) {
            System.out.println("Kode tidak boleh kosong!");
            return false;
        }
        if (courseName == null || courseName.trim().isEmpty()) {
            System.out.println("Nama matakuliah tidak boleh kosong!");
            return false;
        }
        if (sks <= 0) {
            System.out.println("SKS harus lebih dari 0!");
            return false;
        }
        if (semester <= 0) {
            System.out.println("Semester tidak valid!");
            return false;
        }
        // Cek kode duplikat
        if (courseDao.getCourseByCode(code.trim()) != null) {
            System.out.println("Kode matakuliah sudah ada!");
            return false;
        }
        Course course = new Course(code.trim(), courseName.trim(), sks, semester);
        return courseDao.insertCourse(course);
    }

    /**
     * Ambil semua matakuliah
     */
    public List<Course> getAll() {
        return courseDao.getAllCourses();
    }

    /**
     * Update matakuliah
     */
    public boolean update(int courseID, String code, String courseName, int sks, int semester) {
        if (courseName == null || courseName.trim().isEmpty()) {
            System.out.println("Nama matakuliah tidak boleh kosong!");
            return false;
        }
        Course course = new Course(code.trim(), courseName.trim(), sks, semester);
        return courseDao.updateCourse(course);
    }

    /**
     * Hapus matakuliah berdasarkan ID
     */
    public boolean hapus(int courseID) {
        if (courseID <= 0) {
            System.out.println("Course ID tidak valid!");
            return false;
        }
        return courseDao.deleteCourse(courseID);
    }

    /**
     * Cari matakuliah berdasarkan kode
     */
    public Course cariByCode(String code) {
        if (code == null || code.trim().isEmpty()) {
            return null;
        }
        return (Course) courseDao.getCourseByCode(code.trim());
    }

    /**
     * Cari matakuliah berdasarkan ID
     */
    public Course cariByID(int courseID) {
        return courseDao.getCourseByID(courseID);
    }
}

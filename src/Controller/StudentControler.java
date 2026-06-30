/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;
import Dao.StudentDao;
import Dao.StudentDaoImpl;
import Model.Student;
import java.util.List;


/**
 *
 * @author Ayudwi
 */
public class StudentControler {
    private final StudentDao studentDao;

    public StudentControler() {
        this.studentDao = new StudentDaoImpl();
    }

    /**
     * Tambah mahasiswa baru
     */
    public boolean tambah(String cardID, String name, String nim, String studyProgram) {
        if (cardID == null || cardID.trim().isEmpty()) {
            System.out.println("Card ID tidak boleh kosong!");
            return false;
        }
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Nama tidak boleh kosong!");
            return false;
        }
        if (nim == null || nim.trim().isEmpty()) {
            System.out.println("NIM tidak boleh kosong!");
            return false;
        }
        if (studyProgram == null || studyProgram.trim().isEmpty()) {
            System.out.println("Program studi tidak boleh kosong!");
            return false;
        }
        // Cek NIM duplikat
        if (studentDao.getStudentByNim(nim.trim()) != null) {
            System.out.println("NIM sudah terdaftar!");
            return false;
        }
        Student student = new Student(cardID.trim(), name.trim(), nim.trim(), studyProgram.trim());
        return studentDao.insertStudent(student);
    }

    /**
     * Ambil semua data mahasiswa
     */
    public List<Student> getAll() {
        return studentDao.getAllStudents();
    }

    /**
     * Update data mahasiswa
     */
    public boolean update(int studentID, String cardID, String name, String nim, String studyProgram) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Nama tidak boleh kosong!");
            return false;
        }
        Student student = new Student(cardID.trim(), name.trim(), nim.trim(), studyProgram.trim());
        student.setStudentID(studentID);
        return studentDao.updateStudent(student);
    }

    /**
     * Hapus mahasiswa berdasarkan ID
     */
    public boolean hapus(int studentID) {
        if (studentID <= 0) {
            System.out.println("Student ID tidak valid!");
            return false;
        }
        return studentDao.deleteStudent(studentID);
    }

    /**
     * Cari mahasiswa berdasarkan NIM
     */
    public Student cariByNim(String nim) {
        if (nim == null || nim.trim().isEmpty()) {
            return null;
        }
        return studentDao.getStudentByNim(nim.trim());
    }

    /**
     * Cari mahasiswa berdasarkan ID
     */
    public Student cariByID(int studentID) {
        return studentDao.getStudentByID(studentID);
    }
    
}

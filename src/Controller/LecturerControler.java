/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;
import Dao.LecturerDao;
import Dao.LecturerDaoImpl;
import Model.Lecturer;
import java.util.List;


/**
 *
 * @author Ayudwi
 */
public class LecturerControler {
    private final LecturerDao lecturerDao;

    public LecturerControler() {
        this.lecturerDao = new LecturerDaoImpl();
    }

    /**
     * Tambah dosen baru
     */
    public boolean tambah(String cardID, String name, String nidn, String expertise) {
        if (cardID == null || cardID.trim().isEmpty()) {
            System.out.println("Card ID tidak boleh kosong!");
            return false;
        }
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Nama tidak boleh kosong!");
            return false;
        }
        if (nidn == null || nidn.trim().isEmpty()) {
            System.out.println("NIDN tidak boleh kosong!");
            return false;
        }
        if (expertise == null || expertise.trim().isEmpty()) {
            System.out.println("Keahlian tidak boleh kosong!");
            return false;
        }
        // Cek NIDN duplikat
        if (lecturerDao.getLecturerByNidn(nidn.trim()) != null) {
            System.out.println("NIDN sudah terdaftar!");
            return false;
        }
        Lecturer lecturer = new Lecturer(cardID.trim(), name.trim(), nidn.trim(), expertise.trim());
        return lecturerDao.insertLecturer(lecturer);
    }

    /**
     * Ambil semua data dosen
     */
    public List<Lecturer> getAll() {
        return lecturerDao.getAllLecturers();
    }

    /**
     * Update data dosen
     */
    public boolean update(String nidn, String cardID, String name, String expertise) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Nama tidak boleh kosong!");
            return false;
        }
        Lecturer lecturer = new Lecturer(cardID.trim(), name.trim(), nidn.trim(), expertise.trim());
        return lecturerDao.updateLecturer(lecturer);
    }

    /**
     * Hapus dosen berdasarkan NIDN
     */
    public boolean hapus(String nidn) {
        if (nidn == null || nidn.trim().isEmpty()) {
            System.out.println("NIDN tidak valid!");
            return false;
        }
        return lecturerDao.deleteLecturer(nidn.trim());
    }

    /**
     * Cari dosen berdasarkan NIDN
     */
    public Lecturer cariByNidn(String nidn) {
        if (nidn == null || nidn.trim().isEmpty()) {
            return null;
        }
        return lecturerDao.getLecturerByNidn(nidn.trim());
    }
    
}

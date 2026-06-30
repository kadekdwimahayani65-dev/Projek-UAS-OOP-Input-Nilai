/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;
import Dao.KrsDao;
import Dao.KrsDaoImpl;
import Model.KRS;
import java.util.List;

/**
 *
 * @author Ayudwi
 */
public class KrsControler {
    private final KrsDao krsDao;

    public KrsControler() {
        this.krsDao = (KrsDao) new KrsDaoImpl();
    }

    /**
     * Input nilai KRS mahasiswa
     * @param studentID  ID mahasiswa
     * @param courseID   ID matakuliah
     * @param nilaiSikap nilai sikap (0-100)
     * @param nilaiUTS   nilai UTS (0-100)
     * @param nilaiUAS   nilai UAS (0-100)
     * @param semester   semester
     */
    public boolean inputNilai(int studentID, int courseID,
                               double nilaiSikap, double nilaiUTS, double nilaiUAS,
                               int semester) {
        // Validasi ID
        if (studentID <= 0) {
            System.out.println("Student ID tidak valid!");
            return false;
        }
        if (courseID <= 0) {
            System.out.println("Course ID tidak valid!");
            return false;
        }
        // Validasi nilai
        if (!isNilaiValid(nilaiSikap) || !isNilaiValid(nilaiUTS) || !isNilaiValid(nilaiUAS)) {
            System.out.println("Nilai harus antara 0 - 100!");
            return false;
        }
        // Hitung rata-rata
        double rataRata = (nilaiSikap + nilaiUTS + nilaiUAS) / 3.0;
        return krsDao.insertKRS(studentID, courseID, rataRata, semester);
    }

    /**
     * Ambil KRS berdasarkan mahasiswa
     */
    public List<KRS> getKRSMahasiswa(int studentID) {
        if (studentID <= 0) {
            System.out.println("Student ID tidak valid!");
            return null;
        }
        return krsDao.getKRSByStudent(studentID);
    }

    /**
     * Update nilai KRS
     */
    public boolean updateNilai(int krsID, double nilaiSikap, double nilaiUTS, double nilaiUAS) {
        if (!isNilaiValid(nilaiSikap) || !isNilaiValid(nilaiUTS) || !isNilaiValid(nilaiUAS)) {
            System.out.println("Nilai harus antara 0 - 100!");
            return false;
        }
        double rataRata = (nilaiSikap + nilaiUTS + nilaiUAS) / 3.0;
        return krsDao.updateKRS(krsID, rataRata);
    }

    /**
     * Hapus KRS berdasarkan ID
     */
    public boolean hapus(int krsID) {
        if (krsID <= 0) {
            System.out.println("KRS ID tidak valid!");
            return false;
        }
        return krsDao.deleteKRS(krsID);
    }

    /**
     * Hitung grade dari nilai rata-rata
     */
    public String hitungGrade(double score) {
        if (score >= 85) return "A";
        else if (score >= 75) return "B";
        else if (score >= 60) return "C";
        else return "D";
    }

    /**
     * Hitung rata-rata dari 3 nilai
     */
    public double hitungRataRata(double nilaiSikap, double nilaiUTS, double nilaiUAS) {
        return (nilaiSikap + nilaiUTS + nilaiUAS) / 3.0;
    }

    // Validasi nilai 0-100
    private boolean isNilaiValid(double nilai) {
        return nilai >= 0 && nilai <= 100;
    }
    
}

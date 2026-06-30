/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;
import Model.KRS;
import java.util.List;

/**
 *
 * @author Ayudwi
 */
public interface KrsDao {
    boolean insertKRS(int studentID, int courseID, double score, int semester);
    List<KRS> getKRSByStudent(int studentID);
    boolean deleteKRS(int krsID);
    boolean updateKRS(int krsID, double score);    
}

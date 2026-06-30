/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import Model.Person;
import Model.KRS;
import java.util.ArrayList;

/**
 *
 * @author Ayudwi
 */
public class Student extends Person {
    private int studentID;
    private String cardID;
    private String nim;
    private String studyProgram;
    private final ArrayList<KRS> krsList;

    public Student(String cardID, String name, String nim, String studyProgram) {
        super(cardID, name);
        this.cardID       = cardID;
        this.nim          = nim;
        this.studyProgram = studyProgram;
        this.krsList      = new ArrayList<>();
    }

    @Override
    public String toString() {
        return this.name;
    }

    public String getCardID() {
        return cardID;
    }

    public String getNim() {
        return nim;
    }

    public String getName() {
        return name;
    }

    public String getStudyProgram() {
        return studyProgram;
    }

    public void addKRS(KRS krs) {
        krsList.add(krs);
    }

    public ArrayList<KRS> getKrsList() {
        return krsList;
    }
    public int getStudentID() {
    return studentID;
    }

    public void setStudentID(int studentID) {
    this.studentID = studentID;
    }
    
}

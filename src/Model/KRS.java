/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import Model.Course;

/**
 *
 * @author Ayudwi
 */
public class KRS {
    private Course course;
    private double score;
    private String grade;
    private Lecturer Lecture;
    private int semester;

    public KRS(Course course, double score) {
        this.course = course;
        this.score  = score;
        this.grade  = setGrade();
    }
    public void setLecture(Lecturer lecture) {
        this.Lecture=lecture;
    }
    public void setSemester(int semester){
        this.Lecture=Lecture;
    }
    public Lecturer getLecturer(){
        return Lecture;
    }

    public Course getCourse() {
        return course;
    }

    public double getScore() {
        return score;
    }

    public String getGrade() {
        return grade;
    }

    public String setGrade() {
        if (score >= 85)
            return "A";
        else if (score >= 75)
            return "B";
        else if (score >= 60)
            return "C";
        else
            return "D";
    }
}

package com.school.model;

public class Grade {
    private int id;
    private int studentId;
    private String lessonName;
    private int midterm;
    private int finalExam;

    public Grade() {}

    public Grade(int id, int studentId, String lessonName, int midterm, int finalExam) {
        this.id = id;
        this.studentId = studentId;
        this.lessonName = lessonName;
        this.midterm = midterm;
        this.finalExam = finalExam;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public String getLessonName() { return lessonName; }
    public void setLessonName(String lessonName) { this.lessonName = lessonName; }

    public int getMidterm() { return midterm; }
    public void setMidterm(int midterm) { this.midterm = midterm; }

    public int getFinalExam() { return finalExam; }
    public void setFinalExam(int finalExam) { this.finalExam = finalExam; }

    public double getAverage() {
        return (midterm * 0.4) + (finalExam * 0.6);
    }
}

package com.sivaji.javainterview.collections;

public class Student {

    private Integer studentId;
    private String studentName;
    private Double marks;

    public Student(Integer studentId, String studentName, Double marks) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.marks = marks;
    }

    public Integer getStudentId() {
        return studentId;
    }

    public Double getMarks() {
        return marks;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentId(Integer studentId) {
        this.studentId = studentId;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setMarks(Double marks) {
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "Student{" +
                "studentId=" + studentId +
                ", studentName='" + studentName + '\'' +
                ", marks=" + marks +
                '}';
    }
}

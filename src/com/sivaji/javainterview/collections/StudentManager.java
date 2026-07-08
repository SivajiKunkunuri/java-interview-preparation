package com.sivaji.javainterview.collections;

import java.util.ArrayList;

public class StudentManager {

    ArrayList<Student> students = new ArrayList<>();

    // Add Student
    public void addStudent(Student s){
        students.add(s);
    }

    // Remove Student
    public void removeStudent(Student student){
        students.remove(student);
    }

    public Student searchStudent(Integer studentId){
        for(Student stud : students) {
            if (stud.getStudentId() == studentId) return stud;
        }
        return null;
    }

    public void updateMarks(Integer studentId, Double newMarks){
        Student s = searchStudent(studentId);
        if(s != null){
            s.setMarks(newMarks);
        }
    }

    public void displayAll(){
        for(Student s : students){
            System.out.println(s);
        }
    }

    public static void main(String[] args) {
        StudentManager studentManager = new StudentManager();

        studentManager.addStudent(new Student(45, "Rohit", 86.9));
        studentManager.addStudent(new Student(18, "Mandana", 67.9));
        studentManager.addStudent(new Student(55, "Pollard", 78.9));
        Student s1 = new Student(32, "Holland", 78.9);
        studentManager.addStudent(s1);

        System.out.println("All Students:: ");
        studentManager.displayAll();

        System.out.println("\nSearch ID 18: ");
        System.out.println(studentManager.searchStudent(18));

        System.out.println("\nUpdate Marks for ID 545:");
        studentManager.updateMarks(45, 96.4);
        studentManager.displayAll();

        System.out.println("\nRemove Student:");
        studentManager.removeStudent(s1);
        studentManager.displayAll();
    }




}

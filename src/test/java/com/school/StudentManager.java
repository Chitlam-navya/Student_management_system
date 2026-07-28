package com.school;

import java.util.ArrayList;

public class StudentManager {
    private ArrayList<Student> studentList = new ArrayList<>();

    public void addStudent(Student student) {
        studentList.add(student);
        System.out.println(student.getName() + " added successfully!");
    }

    public void displayAllStudents() {
        if (studentList.isEmpty()) {
            System.out.println("The classroom is empty!");
            return;
        }
        System.out.println("\n--- Student List ---");
        for (Student s : studentList) {
            System.out.println(s);
        }
    }

    public void deleteStudent(int rollNumber) {
        Student toRemove = null;
        for (Student s : studentList) {
            if (s.getRollNumber() == rollNumber) {
                toRemove = s;
                break;
            }
        }

        if (toRemove != null) {
            studentList.remove(toRemove);
            System.out.println("Removed student: " + toRemove.getName());
        } else {
            System.out.println("Student with Roll Number " + rollNumber + " not found.");
        }
    }
}
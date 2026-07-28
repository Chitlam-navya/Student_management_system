package com.school;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentManager manager = new StudentManager();
        boolean running = true;

        System.out.println("🏫 Welcome to the School Management System! 🏫");

        while (running) {
            System.out.println("\nWhat would you like to do?");
            System.out.println("1. Add a Student");
            System.out.println("2. View All Students");
            System.out.println("3. Delete a Student");
            System.out.println("4. Exit");
            System.out.print("Enter your choice (1-4): ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Roll Number: ");
                    int roll = scanner.nextInt();
                    scanner.nextLine(); 
                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Age: ");
                    int age = scanner.nextInt();

                    Student newStudent = new Student(roll, name, age);
                    manager.addStudent(newStudent);
                    break;

                case 2:
                    manager.displayAllStudents();
                    break;

                case 3:
                    System.out.print("Enter Roll Number to delete: ");
                    int deleteRoll = scanner.nextInt();
                    manager.deleteStudent(deleteRoll);
                    break;

                case 4:
                    running = false;
                    System.out.println("Goodbye! Have a great day at school!");
                    break;

                default:
                    System.out.println("Invalid choice! Please pick numbers 1, 2, 3, or 4.");
            }
        }
        scanner.close();
    }
}
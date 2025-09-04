/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author LENOVO T495
 */
public class Student {
    String studentId;
    String name;
    int grade;

    // Constructor to create a new student
    public Student(String studentId, String name, int grade) {
        this.studentId = studentId;
        this.name = name;
        this.grade = grade;
    }

    // Display student info
    public void display() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name     : " + name);
        System.out.println("Grade    : " + grade);
        System.out.println("---------------------------");
    }
}
package com.internship;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class StudentDetails {

    String name;
    int age;
    String college;
    String course;
    double per;
    boolean enrolled;

    public void input() throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter Student Name:");
        name = br.readLine();

        System.out.println("Enter Student Age:");
        age = Integer.parseInt(br.readLine());

        System.out.println("Enter College Name:");
        college = br.readLine();

        System.out.println("Enter Course Name:");
        course = br.readLine();

        System.out.println("Enter Percentage:");
        per = Double.parseDouble(br.readLine());

        System.out.println("Enter Enrolled Status (true/false):");
        enrolled = Boolean.parseBoolean(br.readLine());
    }

    public void display() {

        System.out.println("\n========== STUDENT DETAILS ==========");

        System.out.println("Student Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("College: " + college);
        System.out.println("Course: " + course);
        System.out.println("Percentage: " + per);
        System.out.println("Enrolled: " + enrolled);

        System.out.println("=====================================");
    }

    public static void main(String[] args) throws Exception {

        StudentDetails student = new StudentDetails();

        student.input();

        student.display();
    }
}
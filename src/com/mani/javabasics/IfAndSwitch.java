package com.mani.javabasics;

import java.util.Scanner;

public class IfAndSwitch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);

        // Example 1: Student Info
        String studentName = "Manikanta";
        int studentAge = 19;
        char studentGrade = 'B';
        boolean isEnrolled = true;

        System.out.println("Student Info:");
        System.out.println("Name: " + studentName);
        System.out.println("Age: " + studentAge);
        System.out.println("Grade: " + studentGrade);
        System.out.println("Enrolled: " + isEnrolled);

        // If-Else: Check eligibility for exam
        if (studentAge >= 18 && isEnrolled) {
            System.out.println(studentName + " is eligible for the exam.");
        } else {
            System.out.println(studentName + " is not eligible for the exam.");
        }

        // Ternary: Assign scholarship status
        String scholarship = (studentGrade == 'A' || studentGrade == 'B') ? "Approved" : "Not Approved";
        System.out.println("Scholarship: " + scholarship);

        // Switch-Case: Simple menu
        System.out.println("\nSelect an option:");
        System.out.println("1. View Profile");
        System.out.println("2. Check Eligibility");
        System.out.println("3. Scholarship Status");
        System.out.print("Enter choice (1-3): ");
        int choice = scanner.nextInt();

        switch (choice) {
            case 1 -> System.out.println("Profile: " + studentName + ", Age: " + studentAge + ", Grade: " + studentGrade);
            case 2 -> System.out.println("Eligibility: " + (studentAge >= 18 && isEnrolled ? "Eligible" : "Not Eligible"));
            case 3 -> System.out.println("Scholarship: " + scholarship);
            default -> System.out.println("Invalid choice.");
        }

        scanner.close();

	}

}

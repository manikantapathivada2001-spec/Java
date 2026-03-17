package com.mani.javabasics;

import java.util.Scanner;

public class JavaLoopsDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);

        // 1️⃣ For Loop - Print numbers 1 to 5
        System.out.println("For Loop: Numbers from 1 to 5");
        for (int i = 1; i <= 5; i++) {
            System.out.println("Number: " + i);
        }

        // 2️⃣ While Loop - Counting down students present
        int totalStudents = 3;
        int present = 1;
        System.out.println("\nWhile Loop: Marking students present");
        while (present <= totalStudents) {
            System.out.println("Student " + present + " is present.");
            present++;
        }

        // 3️⃣ Do-While Loop - Simple menu
        int choice;
        do {
            System.out.println("\nMenu Options:");
            System.out.println("1. Greet");
            System.out.println("2. Show Info");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> System.out.println("Hello! Welcome to Java Loops Demo.");
                case 2 -> System.out.println("This program demonstrates for, while, and do-while loops.");
                case 3 -> System.out.println("Exiting menu...");
                default -> System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 3);

        scanner.close();
	}

}

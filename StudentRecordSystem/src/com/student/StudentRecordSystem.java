package com.student;
import java.util.Scanner;
public class StudentRecordSystem {

    static int[] studentIds = new int[100];
    static String[] studentNames = new String[100];
    static int[] studentAges = new int[100];
    static String[] studentDepartments = new String[100];
    static double[] studentMarks = new double[100];

    static int totalStudents = 0;

    public static void addStudent(Scanner sc) {
        if (totalStudents == 100) {
            System.out.println("Cannot add more students.");
            return;
        }

        System.out.print("Enter Student ID: ");
        studentIds[totalStudents] = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        studentNames[totalStudents] = sc.nextLine();

        System.out.print("Enter Student Age: ");
        studentAges[totalStudents] = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Department: ");
        studentDepartments[totalStudents] = sc.nextLine();

        System.out.print("Enter Marks: ");
        studentMarks[totalStudents] = sc.nextDouble();

        totalStudents++;
        System.out.println("Student added successfully.");
    }

    public static void displayStudents() {
        if (totalStudents == 0) {
            System.out.println("No student records found.");
            return;
        }

        System.out.println("\nStudent Records:");
        for (int i = 0; i < totalStudents; i++) {
            System.out.println("---------------------------");
            System.out.println("Student ID: " + studentIds[i]);
            System.out.println("Name: " + studentNames[i]);
            System.out.println("Age: " + studentAges[i]);
            System.out.println("Department: " + studentDepartments[i]);
            System.out.println("Marks: " + studentMarks[i]);
        }
        System.out.println("---------------------------");
    }

    public static void searchStudentById(Scanner sc) {
        if (totalStudents == 0) {
            System.out.println("No student records available.");
            return;
        }

        System.out.print("Enter Student ID to search: ");
        int searchId = sc.nextInt();
        boolean found = false;

        for (int i = 0; i < totalStudents; i++) {
            if (studentIds[i] == searchId) {
                System.out.println("Student Found:");
                System.out.println("Student ID: " + studentIds[i]);
                System.out.println("Name: " + studentNames[i]);
                System.out.println("Age: " + studentAges[i]);
                System.out.println("Department: " + studentDepartments[i]);
                System.out.println("Marks: " + studentMarks[i]);
                found = true;
                break;
            }
        }

        if (found == false) {
            System.out.println("Student not found.");
        }
    }

    public static void calculateAverageMarks() {
        if (totalStudents == 0) {
            System.out.println("No student records available.");
            return;
        }

        double sum = 0;

        for (int i = 0; i < totalStudents; i++) {
            sum = sum + studentMarks[i];
        }

        double average = sum / totalStudents;
        System.out.println("Average Marks of all students: " + average);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== Student Record Management System =====");
            System.out.println("1. Add New Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Calculate Average Marks");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStudent(sc);
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    searchStudentById(sc);
                    break;

                case 4:
                    calculateAverageMarks();
                    break;

                case 5:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice. Please enter a valid option.");
            }

        } while (choice != 5);

        sc.close();
    }
}
package task5;

import java.util.Arrays;
import java.util.Set;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.Scanner

public class Task5 {

  public static void main(String[] args) {

    // Create a StudentRegistry
    StudentRegistry registry = new StudentRegistry();

    // Create a StudentLogger and register it as an observer
    StudentLogger logger = new StudentLogger();
    registry.addObserver(logger);

    // Create a Scanner Object
    Scanner scanner = new Scanner(System.in);

    // Add a welcome message to the University Management System
    System.out.println("Welcome to the University Management System!");

    // Loop to keep the program running until the user decides to exit
    while (true) {
      // Display menu options
      System.out.println("\nWhat would you like to do?");
      System.out.println("1. Person Management");
      System.out.println("2. Course Management");
      System.out.println("3. Exit");

      // Get user choice
      System.out.print("Enter your choice: ");
      int choice = scanner.nextInt();

      // Handle user choice
      if (choice == 1) {
        //Display Person Management Options:
        System.out.println("\nPerson Management Options:");
        System.out.println("1. Manage Students");
        System.out.println("2. Manage Professors");
        System.out.println("3. Manage Staff");
        System.out.println("4. Back to Main Menu");

        // Get user choice for Person Management
        System.out.print("Enter your choice: ");
        int personChoice = scanner.nextInt();

        // Handle user choice for Person Management
        if (personChoice == 1) {
          //Display Person Management Options:
        System.out.println("\n Select a Student:");
        System.out.println("1. Select A Student");
        System.out.println("2. Display all Students");
        System.out.println("3. Back to Person Management Menu");

          // Get user choice for Student Management
          System.out.print("Enter your choice: ");
          int studentChoice = scanner.nextInt();

          // Handle user choice for Student Management
          if (studentChoice == 1) {
            // Call the Student Management program
          } else if (studentChoice == 2) {
            // Display all students in the registry
            ArrayList<Student> students = registry.getStudents();
            if (students.isEmpty()) {
              System.out.println("No students found in the registry.");
            } else {
              System.out.println("\nList of Students:");
              for (Student student : students) {
                System.out.println(student);
              }
            }
          } else if (studentChoice == 3) {
            // Go back to the Person Management menu
            continue;
          } else {
            System.out.println("Invalid choice. Returning to Person Management menu...");
          }
        
        } else if (personChoice == 2) {
          // Call the Professor Management program
        } else if (personChoice == 3) {
          // Call the Staff Management program
        } else if (personChoice == 4) {
          // Go back to the main menu
          continue;
        } else {
          System.out.println("Invalid choice. Returning to main menu...");
        }
        
      } else if (choice == 2) {
        // Call the Course Management program
        
      } else if (choice == 3) {
        // Exit the program
        System.out.println("Exiting the University Management System...");
        break;
      } else {
        System.out.println("Invalid choice. Please try again.");
      }
    }
    System.out.println("\n\n***************************************************************");
    System.out.println("Thank you for using the University Management System. Goodbye!");
    System.out.println("***************************************************************\n\n");
  }
}

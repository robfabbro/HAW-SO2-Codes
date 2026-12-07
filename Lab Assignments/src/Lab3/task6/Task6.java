package task6;

import java.util.Scanner;

public class Task6 {

  // initialise scanner with global scope
  private static Scanner scanner = new Scanner(System.in);
  
  public static void main(String[] args) throws Exception {
    
    // Greeting Message
    System.out.println("\nWelcome to the Student Management System!");
    
    // Initialise Student Registry Object
    StudentRegistry studentRegistry = new StudentRegistry();

    MenuMain menu = new MenuMain(scanner, studentRegistry);
    menu.start();

    scanner.close();

  }
}

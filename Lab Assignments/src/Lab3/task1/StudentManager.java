package task1;

import java.util.Scanner;

public class StudentManager {

  private static final int MAX_NUMBER = 500;
  private Student[] students = new Student[MAX_NUMBER];

  // Method to add a student to the array
  public void addStudent(Student student) {
    for (int i = 0; i < MAX_NUMBER; i++) {
      if (students[i] == null) {
        students[i] = student;
        return;
      }
    }
    System.out.println("Cannot add more students. Maximum number reached.");
  }

  // Method to display all students
  public void displayAllStudents() {
    System.out.println("\nList of Students:");
    for (Student student : students) {
      if (student != null) {
        System.out.println("Matriculation Number: " + student.getMatriculationNumber() +
            ", Name: " + student.getFirstName() + " " + student.getLastName() +
            ", Change Date: " + student.getChangeDay() + "/" + student.getChangeMonth() + "/" + student.getChangeYear());
      }
    }
  }

  // Method to get a student by index
  public Student getStudent(int index) {
    if (index >= 0 && index < MAX_NUMBER) {
      return students[index];
    }
    return null;
  }

  // Method to display maximum managable number of students
  public int getMaxNumber() {
    return MAX_NUMBER;
  }

  // Method to get the number of students currently in the array
  public int getCurrentNumberOfStudents() {
    int count = 0;
    for (Student student : students) {
      if (student != null) {
        count++;
      }
    }
    return count;
  }

  //User input methods:
  public static void main(String[] args) {
    // Console input
    Scanner scanner = new Scanner(System.in);

    System.out.print("Enter something here: ");
    String input = scanner.nextLine();
    System.out.println("You entered \"" + input + "\"");

    // If a number is needed for case distinction (e.g., age of majority):
    System.out.print("Enter your age: ");
    int age = scanner.nextInt();
    if (age >= 18) {
      System.out.println("Of age.");
    } else {
      System.out.println("Not yet of age.");
    }

    scanner.close();
  }

  public static int promptStudentManagerProgram() {
    Scanner scanner = new Scanner(System.in);
    System.out.println("\n What would you like to do?");
    System.out.println("1 = student_1");
    System.out.println("2 = student_2");
    System.out.println("3 = student_3");
    System.out.println("4 = display all students");
    System.out.println("5 = show number of students created");
    System.out.println(MAX_NUMBER + 1 + " = display all students");
    System.out.println(MAX_NUMBER + 2 + " = display maximum number of students");
    System.out.println("0 = exit program\n");

    int choice = scanner.nextInt();
    return choice;
  }

  public static String getPersonFirstName() {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Enter first name: ");
    String firstName = scanner.nextLine();
    return firstName;
  }

  public static String getPersonLastName() {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Enter last name: ");
    String lastName = scanner.nextLine();
    return lastName;
  }

  public static int getPersonChangeDay() {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Enter day of name change (1-31): ");
    int day = scanner.nextInt();

    if (day < 1 || day > 31) {
      System.out.println("Invalid day. Please enter a value between 1 and 31.");
      // Recursive call to ask for input again
      return getPersonChangeDay(); 
    }

    return day;
  }

  public static int getPersonChangeMonth() {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Enter month of name change (1-12): ");
    int month = scanner.nextInt();

    if (month < 1 || month > 12) {
      System.out.println("Invalid month. Please enter a value between 1 and 12.");
      // Recursive call to ask for input again
      return getPersonChangeMonth();
    }

    return month;
  }

  public static int getPersonChangeYear() {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Enter year of name change (e.g., 2024): ");
    int year = scanner.nextInt();

    if (year < 1900 ) {
      System.out.println("Invalid year. Please enter a value greater than 1900");
      // Recursive call to ask for input again
      return getPersonChangeYear(); 
    }

    return year;
  }
} 
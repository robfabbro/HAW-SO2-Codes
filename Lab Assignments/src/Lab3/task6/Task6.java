package task6;

import java.util.Scanner;

public class Task6 {

  // initialise scanner with global scope
  private static Scanner scanner = new Scanner(System.in);

  public static void main(String[] args) throws Exception {

    // Greeting Message
    System.out.println("\nWelcome to the Student Management System!");

    // Initialise Student Registry Object
    PersonRegistry personRegistry = new PersonRegistry();

    // Create dummy data of my Students, Staff and Professors to add to the Registry...
    Student student1 = new Student("Andrew", "Awesome", 20, 3001, 60.0);
    Student student2 = new Student("Belinda", "Ballistic", 18, 4002, 90.0);
    Student student3 = new Student("Carl", "Cool", 26, 5003, 75.0);
    Staff staff1 = new Staff("Daphne", "Dangerous", 25, "Tutor");
    Staff staff2 = new Staff("Ethan", "Emphatic", 33, "Helper");
    Staff staff3 = new Staff("Francessa", "Fearless", 41, "Cleaner");
    Professor professor1 = new Professor("George", "Geil", 42, "Design");
    Professor professor2 = new Professor("Heidi", "Happy", 61, "Life Sciences");
    Professor professor3 = new Professor("Igor", "Invincible", 58, "Information Engineering");

    personRegistry.addPerson(student1);
    personRegistry.addPerson(student2);
    personRegistry.addPerson(student3);
    personRegistry.addPerson(staff1);
    personRegistry.addPerson(staff2);
    personRegistry.addPerson(staff3);
    personRegistry.addPerson(professor1);
    personRegistry.addPerson(professor2);
    personRegistry.addPerson(professor3);


    MenuMain menu = new MenuMain(scanner, personRegistry);
    menu.start();

    scanner.close();

  }
}

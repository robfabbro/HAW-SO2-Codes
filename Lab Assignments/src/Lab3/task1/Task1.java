package task1;

public class Task1 {
  public static void main(String[] args) throws Exception {

    // Greeting Message
    System.out.println("\nMoin Moin!");
    System.out.println("\nWelcome to the Student Management System!");

    // Creates Student Manager Object
    StudentManager studentManager = new StudentManager();

    // Creates 3 Student Objects to the Manager Program
    studentManager.addStudent(new Student("Alice", "Smith", 1, 1, 2020));
    studentManager.addStudent(new Student("Bob", "Johnson", 15, 5, 2021));
    studentManager.addStudent(new Student("Charlie", "Brown", 30, 9, 2022));

    while (true) {

      // Reads user input and store it in variable choice
      int choice = StudentManager.promptStudentManagerProgram();
      System.out.println("\nYou selected: " + choice);

      if (choice >= 1 && choice <= 3) {// IF choice = 1 OR 2 OR 3 THEN
        // Asks and Read user input for first name, last name, day, month, year
        String firstName = StudentManager.getPersonFirstName();
        String lastName = StudentManager.getPersonLastName();
        int day = StudentManager.getPersonChangeDay();
        int month = StudentManager.getPersonChangeMonth();
        int year = StudentManager.getPersonChangeYear();

        // Checks if selected person can change name
        boolean canChangeName = false;
        Student fetchedStudent = studentManager.getStudent(choice - 1);
        if (fetchedStudent != null) {
          canChangeName = fetchedStudent.canChangeName(day, month, year);
        } else {
          System.out.println("Invalid student selection... Please try again.");
          continue;
        }

        // IF allowed THEN Change name of selected person and display their information
        if (canChangeName) {
            fetchedStudent.changeName(firstName, lastName, day, month, year);
            fetchedStudent.displayInfo();
        } else { // ELSE Display error: "Name cannot be changed within 3 years."
          System.out.println("\n----------------------------");
          System.out.println("\u001B[31mName cannot be changed \u001B[0m");
          System.out.println("\u001B[31mDate is within 3 years.\u001B[0m");
          System.out.println("----------------------------\n");
        }

      } else if (choice == 4) { // ELSE IF choice = 4 THEN Display information of all persons
        studentManager.displayAllStudents();
      } else if (choice == 5) {
        // ELSE IF choice = 5 THEN Display the number of persons created
        System.out.println("\nNumber of persons created: " + Person.getPersonCount());
      } else if (choice == studentManager.getMaxNumber() + 1) { // ELSE IF choice = MAX_NUMBER + 1 THEN Display all students
        studentManager.displayAllStudents();
      } else if (choice == studentManager.getMaxNumber() + 2) { // ELSE IF choice = MAX_NUMBER + 2 THEN Display maximum number of students
        System.out.println("\nMaximum number of students manageable by the program: " + studentManager.getMaxNumber()); 
      } else if (choice == 0) { // IF choice = 0 THEN end program
        System.out.println("Exiting program. Tschüss!\n");
        return;
      } else {// IF choice is invalid THEN end program with error message
        System.out.println("Invalid selection :" + choice + ", exiting program. Auf Wiedersehen!\n");
        return;
      }
    }
  }
}

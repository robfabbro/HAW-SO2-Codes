package task6;

import java.util.Scanner;

public class MenuChoosePersonType extends AbstractMenu {

  private String selectedMenu;

  public MenuChoosePersonType(Scanner scanner, PersonRegistry personRegistry, String selectedMenu) {
    super(scanner, personRegistry);
    this.selectedMenu = selectedMenu;
  }

  @Override
  public void start() {

    System.out.println("\nWhich type of person would you like to " + selectedMenu + "?");
    System.out.println("----------------------------------");
    System.out.println("1. Student");
    System.out.println("2. Professor");
    System.out.println("3. Staff");
    System.out.println("0. Return to Previous Menu");

    int choice = promptInt(
        "Choice: ", 0, 3);

    if (selectedMenu != "add") {
      switch (choice) {
        case 1:
          new MenuSearchPerson(scanner, personRegistry, selectedMenu, "Student").start();
          break;

        case 2:
          new MenuSearchPerson(scanner, personRegistry, selectedMenu, "Professor").start();
          break;

        case 3:
          new MenuSearchPerson(scanner, personRegistry, selectedMenu, "Staff").start();
          break;
      }
    } else {

      String personType = "";

      switch (choice) {
        case 1:
          personType = "Student";
          break;

        case 2:
          personType = "Professor";
          break;

        case 3:
          personType = "Staff";
          break;
      }

      String enteredFirstName = promptString("Enter first name of the " + personType + ": ");
      String enteredLastName = promptString("Enter last name of the " + personType + ": ");
      int enteredAge = promptInt("Enter the age of the " + personType + ": ", 1, 120);

      Person personToAdd;

      switch (choice) {
        case 1:
          personToAdd = new Student(enteredFirstName, enteredLastName, enteredAge);
          break;

        case 2:
          personToAdd = new Professor(enteredFirstName, enteredLastName, enteredAge);

        case 3:
          personToAdd = new Staff(enteredFirstName, enteredLastName, enteredAge);
          break;
          default:
          personToAdd = new Person(enteredFirstName, enteredLastName, enteredAge);
          break;
      }

      personRegistry.addPerson(personToAdd);
    }
  }

  public String getSelectedMenu() {
    return selectedMenu;
  }
}
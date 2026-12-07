package task6;

import java.util.Scanner;

public class MenuPersonManagement
    extends AbstractMenu {

  public MenuPersonManagement(Scanner scanner, PersonRegistry personRegistry) {
    super(scanner, personRegistry);
  }

  @Override
  public void start() {

    int choice;

    do {

      System.out.println("\nPERSON MANAGEMENT");
      System.out.println("----------------------------------");
      System.out.println("What would you like to do next?");
      System.out.println("----------------------------------");
      System.out.println("1. Add Multiple Persons (with File Import)");
      System.out.println("2. Add Single Person (with Terminal Input)");
      System.out.println("3. Edit/Remove Person");
      System.out.println("4. Display All Persons In System");
      System.out.println("5. Export The List of Persons (Either By CSV or JSON)");
      System.out.println("0. Return to Main Menu");

      choice = promptInt("Choice: ", 0, 5);

      switch (choice) {

        case 1:
          new MenuImportPersons(scanner, personRegistry).start();
          break;

        case 2:
          new MenuChoosePersonType(scanner, personRegistry, "add").start();
          break;

        case 3:
          new MenuEditRemovePerson(scanner, personRegistry).start();
          break;

        case 4:
          displayAllPersons();
          break;

        case 5:
          new MenuExportPersons(scanner, personRegistry).start();
          break;
      }

    } while (choice != 0);
  }

  private void displayAllPersons() {

  }
}
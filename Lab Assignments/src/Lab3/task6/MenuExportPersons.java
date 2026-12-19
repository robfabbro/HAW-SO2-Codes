package task6;

import java.util.Scanner;


public class MenuExportPersons extends AbstractMenu {

  public MenuExportPersons(Scanner scanner, PersonRegistry personRegistry) {
    super(scanner, personRegistry);
  }

  @Override
  public void start() {

    int choice;

    do {

      System.out.println("\nEXPORT DATA TO FILE MANAGEMENT");
      System.out.println("----------------------------------");
      System.out.println("What would you like to do next?");
      System.out.println("----------------------------------");
      System.out.println("1. Export Data to CSV");
      System.out.println("2. Export Data to JSON");
      System.out.println("0. Return to Previous Menu");

      choice = promptInt("Choice: ", 0, 2);

      switch (choice) {
        case 1:
          exportToCSV();
          break;

        case 2:
          exportToJSON();
          break;
      }

    } while (choice != 0);
  }

  public void exportToCSV() {
    try {
      new PersonDataManager().saveToFileCSV(personRegistry.getPersons(), "registry_data.csv");
    } catch (ExceptionDataPersistence e) {
      System.out.println("Error writing to file...");
    }
    System.out.println("Success!");
  }
  
  public void exportToJSON() {
    try {
      new PersonDataManager().saveToFileJson(personRegistry.getPersons(), "registry_data.json");
    } catch (ExceptionDataPersistence e) {
      System.out.println("Error writing to file...");
    }
    System.out.println("Success!");
  }
}

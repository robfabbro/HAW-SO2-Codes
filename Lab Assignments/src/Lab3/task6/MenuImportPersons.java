package task6;

import java.util.Scanner;
import java.util.List;

public class MenuImportPersons extends AbstractMenu {

  public MenuImportPersons(Scanner scanner, PersonRegistry personRegistry) {
    super(scanner, personRegistry);
  }

  @Override
  public void start() {

    System.out.println("\nFILE IMPORT");
    System.out.println("----------------------------------");
    System.out.println("Enter your file name: ");
    String fileName = scanner.nextLine();

    PersonDataManager dataManager = new PersonDataManager();
    List<Person> personsToAdd;
    try {
      personsToAdd = dataManager.loadFromFile(fileName);
    } catch (ExceptionDataPersistence e) {
      System.out.print(e.getMessage());
      personsToAdd = null;
    }

  }

  private void displayAllPersons() {

  }
}
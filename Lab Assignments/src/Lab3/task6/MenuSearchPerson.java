package task6;

import java.util.Scanner;
import java.util.List;

public class MenuSearchPerson extends AbstractMenu {

  private String personType;
  private String selectedMenu;

  public MenuSearchPerson(Scanner scanner, PersonRegistry personRegistry, String selectedMenu, String personType) {
    super(scanner, personRegistry);
    this.personType = personType;
    this.selectedMenu = selectedMenu;
  }

  @Override
  public void start() {

    int choice;

    do {

      System.out.println("\nSEARCH FOR PERSON");
      System.out.println("----------------------------------");
      System.out.println("How will you find the person that you wish to " + selectedMenu + "?");
      System.out.println("----------------------------------");
      System.out.println("1. By ID / Matriculation Number");
      System.out.println("2. By Name");
      System.out.println("3. By Age");
      System.out.println("0. Return to Previous Menu");

      choice = promptInt("Choice: ", 0, 3);

      switch (choice) {
        case 1:
          break;
        case 2:
          break;
        case 3:
          break;
      }

    } while (choice != 0);
  }
}

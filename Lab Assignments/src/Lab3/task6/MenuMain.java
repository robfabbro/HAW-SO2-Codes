package task6;

import java.util.Scanner;

public class MenuMain
    extends AbstractMenu {

  public MenuMain(Scanner scanner, PersonRegistry personRegistry) {
    super(scanner, personRegistry);
  }

  @Override
  public void start() {

    int choice;

    do {
      System.out.println("\nMAIN MENU");
      System.out.println("1. Person Management");
      System.out.println("0. Exit");

      choice = promptInt(
          "Choice: ",
          0,
          1);

      switch (choice) {

        case 1:
          new MenuPersonManagement(scanner, personRegistry).start();
          break;
      }

    } while (choice != 0);

    System.out.println("Exiting the University Management System...");
    System.out.println("\n\n***************************************************************");
    System.out.println("Thank you for using the University Management System. Goodbye!");
    System.out.println("***************************************************************\n\n");

  }
}

package task6;

import java.util.Scanner;

public abstract class AbstractMenu implements InterfaceMenu {

  protected Scanner scanner;
  protected PersonRegistry personRegistry;

  public AbstractMenu(Scanner scanner, PersonRegistry personRegistry) {
    this.scanner = scanner;
    this.personRegistry = personRegistry;
  }

  protected int promptInt(
      String prompt,
      int min,
      int max) {

    while (true) {

      System.out.print(prompt);

      if (!scanner.hasNextInt()) {
        System.out.println(
            "Invalid input.");
        scanner.nextLine();
        continue;
      }

      int choice = scanner.nextInt();
      scanner.nextLine();

      if (choice < min || choice > max) {
        System.out.println(
            "Choice must be between "
                + min + " and " + max);
        continue;
      }

      return choice;
    }
  }
  
  protected String promptString(String prompt) {

    while (true) {

      System.out.print(prompt);

      if (!scanner.hasNextLine()) {
        System.out.println(
            "Invalid input.");
        scanner.nextLine();
        continue;
      }

      String input = scanner.nextLine();

      return input;
    }
  }
}
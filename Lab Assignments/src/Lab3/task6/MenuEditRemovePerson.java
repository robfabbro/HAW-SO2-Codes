package task6;

import java.util.Scanner;

public class MenuEditRemovePerson
    extends AbstractMenu {

  public MenuEditRemovePerson(Scanner scanner, PersonRegistry personRegistry) {
    super(scanner, personRegistry);
  }

  @Override
  public void start() {

    System.out.println("\nEDIT / REMOVE");
    System.out.println("----------------------------------");
    System.out.println("Pick an option?");
    System.out.println("----------------------------------");
    System.out.println("1. Edit");
    System.out.println("2. Remove");
    System.out.println("0. Return to Previous Menu");

    int choice = promptInt(
        "Choice: ",
        0,
        2);

    switch (choice) {
      case 1:
        new MenuChoosePersonType(scanner, personRegistry, "edit").start();
        break;

      case 2:
        new MenuChoosePersonType(scanner, personRegistry, "remove").start();
        break;
    }
  }

  public void addStudent() {
  };

  public void addStaff() {
  };

  public void addProfessor() {
  };
}
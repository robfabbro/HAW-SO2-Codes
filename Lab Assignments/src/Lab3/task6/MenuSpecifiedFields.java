package task6;

import java.util.Scanner;

public class MenuSpecifiedFields extends AbstractMenu {

  private Person person;

  public MenuSpecifiedFields(Scanner scanner, PersonRegistry personRegistry, Person person) {
    super(scanner, personRegistry);
    this.person = person;
  }

  @Override
  public void start() {

    System.out.println("\nContinue with " + person.getType() + " specified fields?");
    System.out.println("----------------------------------");
    System.out.println("1. Student");
    System.out.println("2. Professor");
    System.out.println("3. Staff");
    System.out.println("0. Return to Previous Menu");

  }
}
package task5;

public class Staff extends Person {
  // Additional attributes specific to Staff can be added here
  private String position;

  // Constructor
  public Staff() {
    super();
    this.position = "";
  }

  // Constructor with name parameters
  public Staff(String firstName, String lastName) {
    super(firstName, lastName);
    this.position = "";
  }

  // Constructor with name and age parameters
  public Staff(String firstName, String lastName, int age) {
    super(firstName, lastName, age);
    this.position = "";
  }

  // Constructor with all parameters
  public Staff(String firstName, String lastName, int age, String position) {
    super(firstName, lastName, age);
    this.position = position;
  }

  // Getters and Setters
  public String getPosition() {
    return position;
  }

  public void setPosition(String position) {
    this.position = position;
  }

}

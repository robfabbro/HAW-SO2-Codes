package task6;

public class Professor extends Person {

  // Attributes
  private String department;

  // Constructor
  public Professor() {
    super();
    this.department = "";
  }

  // Constructor with name parameters
  public Professor(String firstName, String lastName) {
    super(firstName, lastName);
    this.department = "";
  }

  // Constructor with name and age parameters
  public Professor(String firstName, String lastName, int age) {
    super(firstName, lastName, age);
    this.department = "";
  } 

  // Constructor with name, age and department parameters
  public Professor(String firstName, String lastName, int age, String department) {
    super(firstName, lastName, age);
    this.department = department;
  } 

  // Getters and Setters
  public String getDepartment() {
    return department;
  }

  public void setDepartment(String department) {
    this.department = department;
  }
  
}

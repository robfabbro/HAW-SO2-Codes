package task6;

public class Person {

  // Attributes
  private int id;
  private String firstName;
  private String lastName;

  private int age;

  private static int personCount = 0;
  private static int nextId = 1;

  // Constructor
  public Person() {
    firstName = "";
    lastName = "";
    age = 0;
    personCount++;
    id = nextId++;
  }

  // Constructor with name
  public Person(String firstName, String lastName) {
    this.firstName = firstName;
    this.lastName = lastName;
    personCount++;
    id = nextId++;
  }

  // Constructor with name and age
  public Person(String firstName, String lastName, int age) {
    this.firstName = firstName;
    this.lastName = lastName;
    this.age = age;
    personCount++;
    id = nextId++;
  }

  // Getters and Setters
  public int getId() {
    return id;
  }

  public String getFirstName() {
    return firstName;
  }

  public void setFirstName(String firstName) {
    this.firstName = firstName;
  }

  public String getLastName() {
    return lastName;
  }

  public void setLastName(String lastName) {
    this.lastName = lastName;
  }

  public String getFullName() {
    return firstName + " " + lastName;
  }

  public int getAge() {
    return age;
  }

  public void setAge(int age) {
    if (age < 0) {
      System.out.print("Invalid Age Input: " + age);
    } else {
      this.age = age;
    }
  }

  public static int getPersonCount() {
    return personCount;
  }

  // public String getType(){
  // //
  // }

  // Changes the name and stores the new change date
  public void changeName(String firstName, String lastName) {

    setFirstName(firstName);
    setLastName(lastName);
  }

  // Displays all stored information
  public void displayInfo() {
    System.out.println("First Name: " + this.firstName);
    System.out.println("Last Name: " + this.lastName);
    System.out.println("------------------------------\n");
  }
}
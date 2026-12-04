package task1;

public class Student extends Person {

  // Attributes
  private int matriculationNumber;
  private static int nextMatriculationNumber = 1001; // Start at 1001


  // Constructor
  public Student() {
    super();
    this.matriculationNumber = nextMatriculationNumber++;
  }

  // Constructor with name parameters
  public Student(String firstName, String lastName) {
    super(firstName, lastName);
    this.matriculationNumber = nextMatriculationNumber++;
  }

  // Constructor with all parameters
  public Student(String firstName,
      String lastName,
      int changeDay,
      int changeMonth,
      int changeYear) {
    super(firstName, lastName, changeDay, changeMonth, changeYear);
    this.matriculationNumber = nextMatriculationNumber++;
  }

  // Getters and Setters
  public int getMatriculationNumber() {
    return matriculationNumber;
  }

  public void setMatriculationNumber(int matriculationNumber) {
    this.matriculationNumber = matriculationNumber;
  }
}

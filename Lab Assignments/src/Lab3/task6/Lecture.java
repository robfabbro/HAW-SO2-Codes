package task6;

public class Lecture extends AbstractCourse {
  private boolean isMandatory;

  public Lecture(String courseName, int courseCode) {
    super(courseName, courseCode);
    this.isMandatory = false;
  }

  public Lecture(String courseName, int courseCode, boolean isMandatory) {
    super(courseName, courseCode);
    this.isMandatory = isMandatory;
  }

  // Getters and Setters

  public boolean isMandatory() {
    return isMandatory;
  }

  public void setMandatory(boolean isMandatory) {
    this.isMandatory = isMandatory;
  }

  @Override 
  public void displayInfo() {
    System.out.println("Lecture Course: " + getCourseName() + " (Code: " + getCourseCode() + ")");
    System.out.println("Mandatory: " + (isMandatory ? "Yes" : "No"));
  }
}

package task6;

public class Lab extends AbstractCourse {
  private int maximumCapacity;

  public Lab(String courseName, int courseCode) {
    super(courseName, courseCode);
    this.maximumCapacity = 30; // default maximum capacity
  }

  public Lab(String courseName, int courseCode, int maximumCapacity) {
    super(courseName, courseCode);
    this.maximumCapacity = maximumCapacity;
  }

  // Getters and Setters
  public int getMaximumCapacity() {
    return maximumCapacity;
  }

  public void setMaximumCapacity(int maximumCapacity) {
    this.maximumCapacity = maximumCapacity;
  }

  @Override
  public void displayInfo() {
    System.out.println("Lab Course: " + getCourseName() + " (Code: " + getCourseCode() + ")");
    System.out.println("Maximum Capacity: " + maximumCapacity);
  } 
  
}

package task6;

public class Seminar extends AbstractCourse {
  
  private int maximumCapacity;
  private String presenter;

  public Seminar(String courseName, int courseCode) {
    super(courseName, courseCode);
    this.maximumCapacity = 50; // default maximum capacity
    this.presenter = ""; // default presenter
  }

  public Seminar(String courseName, int courseCode, int maximumCapacity, String presenter) {
    super(courseName, courseCode);
    this.maximumCapacity = maximumCapacity;
    this.presenter = presenter;
  }

  // Getters and Setters
  public int getMaximumCapacity() {
    return maximumCapacity;
  }

  public void setMaximumCapacity(int maximumCapacity) {
    this.maximumCapacity = maximumCapacity;
  }

  public String getPresenter() {
    return presenter;
  }


  public void setPresenter(String presenter) {
    this.presenter = presenter;
  }

  @Override
  public void displayInfo() {
    System.out.println("Seminar Course: " + getCourseName() + " (Code: " + getCourseCode() + ")");
    System.out.println("Maximum Capacity: " + maximumCapacity);
    System.out.println("Presenter: " + presenter);  
  }
}

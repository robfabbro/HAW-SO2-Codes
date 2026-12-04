package task5;

public abstract class Course {
  
  protected String courseName;
  protected int courseCode;
  protected GradingStrategy gradingStrategy;

  public Course(String courseName, int courseCode) {
    this.courseName = courseName;
    this.courseCode = courseCode;
    this.gradingStrategy = new PassFailGradingStrategy(); // Default grading strategy
  }

  public Course(String courseName, int courseCode, GradingStrategy gradingStrategy) {
    this.courseName = courseName;
    this.courseCode = courseCode;
    this.gradingStrategy = gradingStrategy;
  }

  public String getCourseName() {
    return courseName;
  }

  public int getCourseCode() {
    return courseCode;
  }

  void setCourseName(String courseName) {
    this.courseName = courseName;
  }

  void setCourseCode(int courseCode) {
    this.courseCode = courseCode;
  }

  void setGradingStrategy(GradingStrategy gradingStrategy) {
    this.gradingStrategy = gradingStrategy;
  }

  public abstract void displayInfo();
}

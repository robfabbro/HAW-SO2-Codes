package task6;

public abstract class AbstractCourse {
  
  protected String courseName;
  protected int courseCode;
  protected InterfaceGradingStrategy gradingStrategy;

  public AbstractCourse(String courseName, int courseCode) {
    this.courseName = courseName;
    this.courseCode = courseCode;
    this.gradingStrategy = new GradingStrategyPassFail(); // Default grading strategy
  }

  public AbstractCourse(String courseName, int courseCode, InterfaceGradingStrategy gradingStrategy) {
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

  void setGradingStrategy(InterfaceGradingStrategy gradingStrategy) {
    this.gradingStrategy = gradingStrategy;
  }

  public abstract void displayInfo();
}

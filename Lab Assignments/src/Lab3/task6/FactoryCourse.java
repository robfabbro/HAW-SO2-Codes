package task6;

public class FactoryCourse {
  public static AbstractCourse createCourse(String type, String courseName, int courseCode) {
    switch (type.toLowerCase()) {
      case "lecture":
        return new Lecture(courseName, courseCode);
      case "seminar":
        return new Seminar(courseName, courseCode);
      case "lab":
        return new Lab(courseName, courseCode);
      default:
        throw new IllegalArgumentException("Unknown course type: " + type);
    }
  }
  
}

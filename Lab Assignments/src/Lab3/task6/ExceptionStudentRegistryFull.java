package task6;

public class ExceptionStudentRegistryFull extends ExceptionStudentManagement {

  public ExceptionStudentRegistryFull(String message) {
    super(message);
  }

  public ExceptionStudentRegistryFull(String message, Throwable cause) {
    super(message, cause);
  }

  public ExceptionStudentRegistryFull(int maxCapacity) {
    super("Student registry is full. Maximum capacity: " + maxCapacity);
  }

}

package task6;

public class ExceptionStudentManagement extends Exception {

  public ExceptionStudentManagement(String message) {
    super(message);

  }

  public ExceptionStudentManagement(String message, Throwable cause) {

    super(message, cause);
  }
}
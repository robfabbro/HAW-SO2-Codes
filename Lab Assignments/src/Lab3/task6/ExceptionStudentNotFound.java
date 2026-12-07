package task6;

public class ExceptionStudentNotFound extends ExceptionStudentManagement {


  public ExceptionStudentNotFound() {
    super("Student not found.");
  }

  public ExceptionStudentNotFound(int matriculationNumber) {
    super("Student with Matriculation Number " + matriculationNumber + " not found.");
  }

  public ExceptionStudentNotFound(String message) {
    super(message);
  }

  public ExceptionStudentNotFound(String message, Throwable cause) {
    super(message, cause);
  }
  
}

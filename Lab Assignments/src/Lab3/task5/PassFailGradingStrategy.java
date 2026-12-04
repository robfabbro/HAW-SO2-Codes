package task5;

public class PassFailGradingStrategy
    implements GradingStrategy {

  @Override
  public String calculateGrade(double grade) {

    return grade >= 50
        ? "PASS"
        : "FAIL";
  }
}

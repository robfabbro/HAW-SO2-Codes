package task6;

public class GradingStrategyPassFail
    implements InterfaceGradingStrategy {

  @Override
  public String calculateGrade(double grade) {

    return grade >= 50
        ? "PASS"
        : "FAIL";
  }
}

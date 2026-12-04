package task5;

public class ECTSGradingStrategy
    implements GradingStrategy {

  @Override
  public String calculateGrade(double grade) {

    if (grade >= 90)
      return "A";
    if (grade >= 80)
      return "B";
    if (grade >= 70)
      return "C";
    if (grade >= 60)
      return "D";
    if (grade >= 50)
      return "E";

    return "F";
  }
}
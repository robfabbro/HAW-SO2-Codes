package task6;

public class GradingStrategyGerman implements InterfaceGradingStrategy {

    @Override
    public String calculateGrade(double grade) {

        if(grade >= 95) return "1.0";
        if(grade >= 90) return "1.3";
        if(grade >= 85) return "1.7";
        if(grade >= 80) return "2.0";
        if(grade >= 75) return "2.3";
        if(grade >= 70) return "2.7";
        if(grade >= 65) return "3.0";
        if(grade >= 60) return "3.3";
        if(grade >= 55) return "3.7";
        if(grade >= 50) return "4.0";

        return "5.0";
    }
}
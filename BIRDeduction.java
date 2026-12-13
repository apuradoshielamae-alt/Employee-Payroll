package calculation;

public class BIRDeduction {

    public static double calculate(double grossSalary) {

        double monthlySalary = grossSalary * 2;

        if (monthlySalary >= 20000) {
            return grossSalary * 0.15;
        } else {
            return 0;
        }
    }
}
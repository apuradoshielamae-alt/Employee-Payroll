
package calculation;

public class GovernmentDeductions {

    public static double calculateSSS(double grossSalary) {
        return grossSalary * 0.05;
    }

    public static double calculatePagibig(double grossSalary) {
        return grossSalary * 0.02;
    }

    public static double calculatePhilHealth(double grossSalary) {
        return grossSalary * 0.05;
    }
}

package calculation;

public class TotalDeductions {

    public static double calculate(
            double sss,
            double pagibig,
            double philHealth,
            double bir,
            double lateDeduction) {

        return sss + pagibig + philHealth + bir + lateDeduction;
    }
}
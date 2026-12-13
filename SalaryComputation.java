
package calculation;

public class SalaryComputation {

    public static double calculateAttendedDays(double daysPerCutoff, double absentTimes) {
        return daysPerCutoff - absentTimes;
    }

    public static double calculateRegularHours(double hoursWorkedDaily, double attendedDays) {
        return hoursWorkedDaily * attendedDays;
    }

    public static double calculateOvertimePay(double overtimeHours, double hourlyRate) {
        return overtimeHours * hourlyRate;
    }

    public static double calculateTotalHours(double regularHours, double overtimeHours) {
        return regularHours + overtimeHours;
    }

    public static double calculateGrossSalary(double totalHours, double hourlyRate) {
        return totalHours * hourlyRate;
    }
}

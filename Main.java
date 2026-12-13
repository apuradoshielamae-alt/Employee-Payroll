package console;

import java.util.Scanner;

import calculation.SalaryComputation;
import calculation.LateDeduction;
import calculation.GovernmentDeductions;
import calculation.BIRDeduction;
import calculation.TotalDeductions;
import calculation.NetPay;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String choice;

        do {
            String employeeName;
            String weekdays;
            String overtime;
            String late;
            String absent;

            double hoursWorkedDaily;
            double daysPerCutoff;
            double hourlyRate;
            double overtimeHours = 0;
            double lateTimes = 0;
            double absentTimes = 0;

            double sss;
            double pagibig;
            double philHealth;
            double bir;
            double lateDeduction;

            System.out.println("=====================================");
            System.out.println("=      EMPLOYEE PAYROLL SYSTEM      =");
            System.out.println("=====================================");

            System.out.print("Enter Employee Name: ");
            employeeName = scanner.nextLine();

            System.out.print("Enter Hours Worked Daily: ");
            hoursWorkedDaily = scanner.nextDouble();

            System.out.print("Worked on weekdays only? (Y/N): ");
            weekdays = scanner.next();

            System.out.print("How many days per cutoff? ");
            daysPerCutoff = scanner.nextDouble();

            System.out.print("Enter Hourly Rate: PHP ");
            hourlyRate = scanner.nextDouble();

            System.out.print("Worked overtime? (Y/N): ");
            overtime = scanner.next();

            if (overtime.equalsIgnoreCase("Y")) {
                System.out.print("How many overtime hours rendered? ");
                overtimeHours = scanner.nextDouble();
            }

            System.out.print("Has been late? (Y/N): ");
            late = scanner.next();

            if (late.equalsIgnoreCase("Y")) {
                System.out.print("How many times late? ");
                lateTimes = scanner.nextDouble();
            }

            System.out.print("Has been absent? (Y/N): ");
            absent = scanner.next();

            if (absent.equalsIgnoreCase("Y")) {
                System.out.print("How many times absent? ");
                absentTimes = scanner.nextDouble();
            }

            // SALARY COMPUTATION

            double attendedDays =
                    SalaryComputation.calculateAttendedDays(
                            daysPerCutoff, absentTimes);

            double regularHours =
                    SalaryComputation.calculateRegularHours(
                            hoursWorkedDaily, attendedDays);

            double overtimePay =
                    SalaryComputation.calculateOvertimePay(
                            overtimeHours, hourlyRate);

            double totalHours =
                    SalaryComputation.calculateTotalHours(
                            regularHours, overtimeHours);

            double grossSalary =
                    SalaryComputation.calculateGrossSalary(
                            totalHours, hourlyRate);

            // LATE DEDUCTION

            lateDeduction =
                    LateDeduction.calculate(lateTimes, hourlyRate);

            // GOVERNMENT DEDUCTIONS

            sss = GovernmentDeductions.calculateSSS(grossSalary);

            pagibig = GovernmentDeductions.calculatePagibig(grossSalary);

            philHealth = GovernmentDeductions.calculatePhilHealth(grossSalary);

            // BIR DEDUCTION

            bir = BIRDeduction.calculate(grossSalary);

            // TOTAL DEDUCTIONS

            double totalDeductions =
                    TotalDeductions.calculate(
                            sss, pagibig, philHealth, bir, lateDeduction);

            // NET PAY

            double netPay =
                    NetPay.calculate(grossSalary, totalDeductions);

            // PAYROLL SUMMARY

            System.out.println("\n=====================================");
            System.out.println("=       EMPLOYEE PAYROLL SUMMARY    =");
            System.out.println("=====================================");

            System.out.println("Employee Name: " + employeeName);

            if (weekdays.equalsIgnoreCase("Y")) {
                System.out.println("Work Schedule: Weekdays Only");
            } else {
                System.out.println("Work Schedule: Includes Weekends");
            }

            System.out.println("-------------------------------------");

            System.out.printf("Days Absent:         %.2f %s%n",
                    absentTimes,
                    absentTimes == 1 ? "day" : "days");

            System.out.printf("Regular Hours:       %.2f hours%n", regularHours);
            System.out.printf("Overtime Hours:      %.2f hours%n", overtimeHours);
            System.out.printf("Overtime Pay:        PHP %.2f%n", overtimePay);
            System.out.printf("Hours per Cutoff:    %.2f hours%n", totalHours);

            System.out.printf("Gross Salary:        PHP %.2f%n", grossSalary);

            System.out.println("-------------------------------------");
            System.out.println("       SALARY DEDUCTIONS             ");
            System.out.println("-------------------------------------");

            System.out.printf("SSS (5%%):            PHP %.2f%n", sss);
            System.out.printf("PAG-IBIG (2%%):       PHP %.2f%n", pagibig);
            System.out.printf("PhilHealth (5%%):     PHP %.2f%n", philHealth);
            System.out.printf("BIR:                 PHP %.2f%n", bir);
            System.out.printf("Late Deduction:      PHP %.2f%n", lateDeduction);

            System.out.println("-------------------------------------");

            System.out.printf("Total Deductions:    PHP %.2f%n", totalDeductions);

            System.out.println("-------------------------------------");

            System.out.printf("NET PAY:             PHP %.2f%n", netPay);

            System.out.println("=====================================\n");

            System.out.print("Do you want to process another employee? (Y/N): ");
            choice = scanner.next();

            scanner.nextLine();

        } while (choice.equalsIgnoreCase("Y"));

        if (choice.equalsIgnoreCase("N")) {
            System.out.println("\nThank you for using the System!");
        } else {
            System.out.println("\nInvalid Choice.");
        }

        scanner.close();
    }
}
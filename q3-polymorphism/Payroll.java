
/*
 * Name: Shaimawu Naagapugu Ibrahim
 * Student ID: 22491157
 * Question: 3 - Polymorphism
 */

public class Payroll {

    // Calculate the total payroll for all employees
    public static double totalPayroll(Employee[] staff) {

        double total = 0.0;

        for (Employee employee : staff) {
            total += employee.calculatePay();
        }

        return total;
    }

    // Calculate a bonus of 10%
    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    // Calculate a bonus using a specified percentage
    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100);
    }

    // Describe an employee based on their actual type
    public static String describe(Employee e) {

        if (e instanceof HourlyEmployee hourly) {

            return e.getName() + " worked "
                    + hourly.getHoursWorked() + " hours.";

        } else if (e instanceof CommissionEmployee commission) {

            return e.getName() + " made sales totalling GHS "
                    + String.format("%.2f", commission.getSalesTotal()) + ".";

        } else {

            return e.getName() + " is on a fixed amount.";
        }
    }
}

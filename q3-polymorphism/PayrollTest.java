
/*
 * Name: Shaimawu Naagapugu Ibrahim
 * Student ID: 22491157
 * Question: 3 - Polymorphism
 */

public class PayrollTest {

    public static void main(String[] args) {

        // Create employees of different types
        Employee salaried = new Employee(
                "Ama Mensah", "ST001", 5000.00);

        Employee hourly = new HourlyEmployee(
                "Kojo Asante", "ST002", 25.00, 180);

        Employee commission = new CommissionEmployee(
                "Akua Owusu", "ST003", 2000.00, 10000.00, 0.05);

        Employee intern = new Intern(
                "Yaw Boateng", "ST004");

        // Store all employees in one Employee array
        Employee[] staff = {
                salaried,
                hourly,
                commission,
                intern
        };

        // Display individual employee information
        System.out.println("===== STAFF PAYROLL SYSTEM =====\n");

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        // Display total payroll
        System.out.println("\n===== TOTAL PAYROLL =====");

        System.out.printf(
                "Total Payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff));

        // Test the default bonus calculation (10%)
        System.out.println("\n===== BONUS CALCULATIONS =====");

        System.out.printf(
                "10%% Bonus for %s: GHS %.2f%n",
                salaried.getName(),
                Payroll.calculateBonus(salaried));

        // Test overloaded bonus calculation (15%)
        System.out.printf(
                "15%% Bonus for %s: GHS %.2f%n",
                commission.getName(),
                Payroll.calculateBonus(commission, 15));

        // Describe every employee
        System.out.println("\n===== EMPLOYEE DESCRIPTIONS =====");

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}


/*
 * Name: Shaimawu Naagapugu Ibrahim
 * Student ID: 22491157
 * Question: 3 - Polymorphism
 */

public class Employee {

    private String name;
    private String staffId;
    private double monthlySalary;

    public Employee(String name, String staffId, double monthlySalary) {
        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    // Get employee name
    public String getName() {
        return name;
    }

    // Get staff ID
    public String getStaffId() {
        return staffId;
    }

    // Calculate employee pay
    public double calculatePay() {
        return monthlySalary;
    }

    // Return employee role
    public String getRole() {
        return "Salaried";
    }

    // Display employee information
    @Override
    public String toString() {
        return String.format(
                "Staff ID: %s | Name: %s | Role: %s | Pay: GHS %.2f",
                getStaffId(),
                getName(),
                getRole(),
                calculatePay());
    }
}

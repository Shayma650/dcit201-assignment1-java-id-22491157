
/*
 * Name: Shaimawu Naagapugu Ibrahim
 * Student ID: 22491157
 * Question: 2 - Inheritance
 */

public class Vehicle {

    // shared properties
    private final String registrationNumber;
    private final int capacity;
    protected double baseFare;

    // constant rate per kilometre
    public static final double RATE_PER_KM = 1.50;

    public Vehicle(String registrationNumber, int capacity, double baseFare) {
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    // get registration number
    public final String getRegistrationNumber() {
        return registrationNumber;
    }

    // Get capacity
    public int getCapacity() {
        return capacity;
    }

    // calculate the standard vehicle fare
    public double calculateFare(double km) {
        return baseFare + RATE_PER_KM * km;
    }

    // vehicle details
    public String getDetails() {
        return "Reg: " + registrationNumber
                + " | Capacity: " + capacity;
    }
}

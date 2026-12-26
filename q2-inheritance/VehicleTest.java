/*
 * Name: Shaimawu Naagapugu Ibrahim
 * Student ID: 22491157
 * Question: 2 - Inheritance
 */

public class VehicleTest {

    public static void main(String[] args) {

        // Create an array of Vehicle objects
        Vehicle[] vehicles = {
                new Trotro("GR-1234-24", 15, 5.00, "Madina - Accra"),
                new Taxi("GR-5678-24", 10.00, true),
                new IntercityBus("AS-1234-25", 45, 20.00, "VIP Jeoun"),
                new VipBus("BA-9876-25", 35, 30.00, "STC", true)
        };

        double distance = 20.0;

        System.out.println("===== TRANSPORT FARE TEST =====");
        System.out.println("Journey Distance: " + distance + " km\n");

        // Loop through each vehicle
        for (Vehicle vehicle : vehicles) {

            System.out.println(vehicle.getDetails());

            System.out.printf(
                    "Fare for %.1f km: GHS %.2f%n",
                    distance,
                    vehicle.calculateFare(distance));

            System.out.println("--------------------------------");
        }
    }
}

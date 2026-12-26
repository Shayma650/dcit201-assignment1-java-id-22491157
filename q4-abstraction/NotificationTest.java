
/*
 * Name: Shaimawu Naagapugu Ibrahim
 * Student ID: 22491157
 * Question: 4 - Abstraction
 */

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        String longMessage = "Your mobile money transaction was successful. "
                + "Thank you for using our service. "
                + "Please keep this message for your records. "
                + "Contact customer support if you need assistance.";

        service.add(new SmsNotification(
                "0241234567",
                longMessage));

        service.add(new SmsNotification(
                "12345",
                "This notification has an invalid phone number."));

        service.add(new EmailNotification(
                "ama@example.com",
                "Your student registration has been confirmed."));

        service.add(new PushNotification(
                "tok_12345678",
                "You have a new notification."));

        // Test notification
        // Notification notification = new Notification(
        //         "0241234567",
        //         "Testing abstraction");

        System.out.println("===== SENDING NOTIFICATIONS =====");

        double totalCost = service.sendAll();

        System.out.printf(
                "%nTotal notification cost: GHS %.2f%n",
                totalCost);

        System.out.println("\n===== SCHEDULING NOTIFICATIONS =====");

        service.scheduleAll("2026-12-27 09:00");
    }
}

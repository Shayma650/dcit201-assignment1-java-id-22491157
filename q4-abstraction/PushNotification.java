
/*
 * Name: Shaimawu Naagapugu Ibrahim
 * Student ID: 22491157
 * Question: 4 - Abstraction
 */

public class PushNotification extends Notification {

    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Push Notification";
    }

    @Override
    public boolean isValidRecipient() {
        String recipient = getRecipient();

        return recipient != null
                && recipient.startsWith("tok_")
                && recipient.length() >= 12;
    }

    @Override
    public double getCost() {
        return 0.0;
    }
}

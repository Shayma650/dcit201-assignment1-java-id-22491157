
/*
 * Name: Shaimawu Naagapugu Ibrahim
 * Student ID: 22491157
 * Question: 4 - Abstraction
 */

public class SmsNotification extends Notification implements Schedulable {

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null
                && getRecipient().matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        int characters = getMessage().length();
        int segments = (int) Math.ceil(characters / 160.0);

        return segments * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS notification scheduled for "
                + getRecipient() + " at " + dateTime + ".";
    }
}

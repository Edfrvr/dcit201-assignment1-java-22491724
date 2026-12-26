// Name: Edward Twumasi
// Student ID: 22491724
// Question 4: Abstraction

public class SmsNotification extends Notification implements Schedulable {

    private static final int CHARS_PER_PART = 160;
    private static final double COST_PER_PART = 0.05;

    public SmsNotification(String phoneNumber, String message) {
        super(phoneNumber, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        String phone = getRecipient();
        return phone != null && phone.matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        int parts = (int) Math.ceil(getMessage().length() / (double) CHARS_PER_PART);
        return parts * COST_PER_PART;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS to " + getRecipient() + " scheduled for " + dateTime;
    }
}

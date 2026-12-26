// Name: Edward Twumasi
// Student ID: 22491724
// Question 4: Abstraction

public class PushNotification extends Notification {

    private static final String TOKEN_PREFIX = "tok_";
    private static final int MIN_TOKEN_LENGTH = 12;

    public PushNotification(String deviceToken, String message) {
        super(deviceToken, message);
    }

    @Override
    public String getChannel() {
        return "Push";
    }

    @Override
    public boolean isValidRecipient() {
        String token = getRecipient();
        return token != null && token.startsWith(TOKEN_PREFIX) && token.length() >= MIN_TOKEN_LENGTH;
    }

    @Override
    public double getCost() {
        return 0.0;
    }
}

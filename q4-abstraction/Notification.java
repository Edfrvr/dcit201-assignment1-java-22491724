// Name: Edward Twumasi
// Student ID: 22491724
// Question 4: Abstraction

public abstract class Notification {

    private static final int PREVIEW_LENGTH = 30;

    private final String recipient;
    private final String message;

    protected Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    public final String send() {
        if (!isValidRecipient()) {
            return "FAILED | " + getChannel() + " | Invalid recipient: " + recipient;
        }
        String preview = message;
        if (message.length() > PREVIEW_LENGTH) {
            preview = message.substring(0, PREVIEW_LENGTH) + "...";
        }
        return "SENT | " + getChannel() + " | To: " + recipient + " | \"" + preview + "\""
                + " | Cost: GHS " + String.format("%.2f", getCost());
    }
}

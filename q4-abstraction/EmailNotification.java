// Name: Edward Twumasi
// Student ID: 22491724
// Question 4: Abstraction

public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String emailAddress, String message) {
        super(emailAddress, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        String email = getRecipient();
        if (email == null) {
            return false;
        }
        int atPosition = email.indexOf('@');
        return atPosition != -1 && email.indexOf('.', atPosition + 1) != -1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email to " + getRecipient() + " scheduled for " + dateTime;
    }
}

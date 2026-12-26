// Name: Edward Twumasi
// Student ID: 22491724
// Question 4: Abstraction

public class NotificationTest {

    public static void main(String[] args) {
        String longMessage = "Reminder: the DCIT 201 lecture has moved from JQB to the N Block for the rest of"
                + " the semester. Please bring your laptops on Thursday for the lab session on abstract"
                + " classes and interfaces.";
        System.out.println("Long SMS length: " + longMessage.length() + " characters");

        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Mid-semester exams start on Monday 12 January."));
        service.add(new SmsNotification("0201112223", longMessage));
        service.add(new EmailNotification("ama.mensah@st.ug.edu.gh", "Your course registration has been approved."));
        service.add(new PushNotification("tok_9f8e7d6c5b", "Your results are out."));
        service.add(new SmsNotification("024123", "This SMS has an invalid phone number."));
        service.add(new EmailNotification("kofi.boateng.st.ug.edu.gh", "This email has no @ sign."));
        service.add(new PushNotification("tok_123", "This token is too short."));

        double totalCost = service.sendAll();
        System.out.println("Total cost of valid notifications: GHS " + String.format("%.2f", totalCost));

        service.scheduleAll("2027-01-05 08:00");
    }
}

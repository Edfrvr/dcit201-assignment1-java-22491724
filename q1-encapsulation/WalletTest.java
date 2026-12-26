// Name: Edward Twumasi
// Student ID: 22491724
// Question 1: Encapsulation (Mobile Money Wallet)

public class WalletTest {

    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0551234890", "4321");
        System.out.println(ama);
        System.out.println(kofi);

        System.out.println("Ama deposits GHS 8000: " + ama.deposit(8000));
        System.out.println("Kofi deposits GHS 1000: " + kofi.deposit(1000));
        System.out.println("Ama deposits GHS 0 (should fail): " + ama.deposit(0));

        System.out.println("Ama withdraws GHS 500 with the wrong PIN (should fail): " + ama.withdraw(500, "0000"));
        System.out.println("Ama withdraws GHS 500: " + ama.withdraw(500, "1234"));
        System.out.println("Ama withdraws GHS 0 (should fail): " + ama.withdraw(0, "1234"));
        System.out.println("Kofi withdraws GHS 2000 but has GHS 1000 (should fail): " + kofi.withdraw(2000, "4321"));

        System.out.println("Ama sends GHS 1000 to Kofi: " + ama.transfer(kofi, 1000, "1234"));
        System.out.println("Ama sends GHS 100 to null (should fail): " + ama.transfer(null, 100, "1234"));
        System.out.println("Ama sends GHS 100 to the same wallet (should fail): " + ama.transfer(ama, 100, "1234"));

        System.out.println("Ama withdraws GHS 4000, today's total would be GHS 5500 (should fail): " + ama.withdraw(4000, "1234"));

        System.out.println("Kofi changes PIN with the wrong old PIN (should fail): " + kofi.changePin("1111", "2468"));
        System.out.println("Kofi changes PIN to 246 (should fail): " + kofi.changePin("4321", "246"));
        System.out.println("Kofi changes PIN from 4321 to 2468: " + kofi.changePin("4321", "2468"));

        try {
            MoMoWallet badPhone = new MoMoWallet("Yaw Asante", "024123456", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Phone 024123456 caught: " + e.getMessage());
        }
        try {
            MoMoWallet badPin = new MoMoWallet("Yaw Asante", "0241234567", "12345");
        } catch (IllegalArgumentException e) {
            System.out.println("PIN 12345 caught: " + e.getMessage());
        }

        System.out.println(ama.getOwnerName() + " | " + ama.getPhoneNumber() + " | GHS " + ama.getBalance() + " | transactions: " + ama.getTransactionCount());
        System.out.println(kofi.getOwnerName() + " | " + kofi.getPhoneNumber() + " | GHS " + kofi.getBalance() + " | transactions: " + kofi.getTransactionCount());

        System.out.println(ama);
        System.out.println(kofi);
    }
}

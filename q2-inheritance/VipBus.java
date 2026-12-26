// Name: Edward Twumasi
// Student ID: 22491724
// Question 2: Inheritance 

public class VipBus extends IntercityBus {

    private static final double VIP_MULTIPLIER = 1.5;

    private boolean hasWifi;

    public VipBus(String registrationNumber, int capacity, double baseFare, String company, boolean hasWifi) {
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    @Override
    public double calculateFare(double km) {
        return super.calculateFare(km) * VIP_MULTIPLIER;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Wi-Fi: " + (hasWifi ? "Yes" : "No");
    }
}

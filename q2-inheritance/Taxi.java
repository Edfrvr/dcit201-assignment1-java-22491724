// Name: Edward Twumasi
// Student ID: 22491724
// Question 2: Inheritance 

public class Taxi extends Vehicle {

    private static final int TAXI_CAPACITY = 4;
    private static final double AC_MULTIPLIER = 1.20;

    private boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, TAXI_CAPACITY, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        if (airConditioned) {
            fare = fare * AC_MULTIPLIER;
        }
        return fare;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | A/C: " + (airConditioned ? "Yes" : "No");
    }
}

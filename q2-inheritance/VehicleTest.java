// Name: Edward Twumasi
// Student ID: 22491724
// Question 2: Inheritance 

public class VehicleTest {

    public static void main(String[] args) {
        Trotro trotro = new Trotro("GR-1234-24", 15, 5.00, "Madina - Circle");
        Taxi taxi = new Taxi("GT-5678-23", 10.00, true);
        IntercityBus bus = new IntercityBus("AS-2468-22", 50, 50.00, "Kumasi Express");
        VipBus vip = new VipBus("GW-1357-24", 30, 80.00, "Golden Coast Travel", true);

        Vehicle[] fleet = {trotro, taxi, bus, vip};

        for (Vehicle v : fleet) {
            System.out.println(v.getClass().getSimpleName() + " | " + v.getDetails());
            System.out.println("    Fare for 20 km: GHS " + String.format("%.2f", v.calculateFare(20)));
        }

        Taxi plainTaxi = new Taxi("GE-9090-24", 10.00, false);
        System.out.println("Taxi without A/C | " + plainTaxi.getDetails());
        System.out.println("    Fare for 20 km: GHS " + String.format("%.2f", plainTaxi.calculateFare(20)));

        System.out.println("Taxi capacity is always 4: " + taxi.getCapacity());
        System.out.println("IntercityBus " + bus.getRegistrationNumber() + " company: " + bus.getCompany());
        System.out.println("VipBus " + vip.getRegistrationNumber() + " inherits getCompany(): " + vip.getCompany());
    }
}

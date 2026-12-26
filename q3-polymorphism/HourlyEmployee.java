// Name: Edward Twumasi
// Student ID: 22491724
// Question 3: Polymorphism

public class HourlyEmployee extends Employee {

    private static final double REGULAR_HOURS = 160;
    private static final double OVERTIME_MULTIPLIER = 1.5;

    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay() {
        if (hoursWorked <= REGULAR_HOURS) {
            return hourlyRate * hoursWorked;
        }
        double overtimeHours = hoursWorked - REGULAR_HOURS;
        return hourlyRate * REGULAR_HOURS + hourlyRate * OVERTIME_MULTIPLIER * overtimeHours;
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}

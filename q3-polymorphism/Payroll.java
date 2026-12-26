// Name: Edward Twumasi
// Student ID: 22491724
// Question 3: Polymorphism

public class Payroll {

    private static final double DEFAULT_BONUS_PERCENT = 10.0;

    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) {
            total += e.calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return calculateBonus(e, DEFAULT_BONUS_PERCENT);
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return h.getName() + " worked " + String.format("%.1f", h.getHoursWorked()) + " hours";
        } else if (e instanceof CommissionEmployee c) {
            return c.getName() + " sold GHS " + String.format("%.2f", c.getSalesTotal());
        } else {
            return e.getName() + " is on a fixed amount of GHS " + String.format("%.2f", e.calculatePay());
        }
    }
}

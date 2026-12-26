// Name: Edward Twumasi
// Student ID: 22491724
// Question 3: Polymorphism

public class PayrollTest {

    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Abena Owusu", "S1001", 4500.00),
            new HourlyEmployee("Kwame Asare", "S1002", 25.00, 170),
            new CommissionEmployee("Efua Mensah", "S1003", 2000.00, 30000.00, 0.05),
            new Intern("Yaw Darko", "S1004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.println("Total payroll: GHS " + String.format("%.2f", Payroll.totalPayroll(staff)));

        Employee efua = staff[2];
        System.out.println("Bonus for " + efua.getName() + " at the default 10%: GHS "
                + String.format("%.2f", Payroll.calculateBonus(efua)));
        System.out.println("Bonus for " + efua.getName() + " at 15%: GHS "
                + String.format("%.2f", Payroll.calculateBonus(efua, 15)));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }

        HourlyEmployee noOvertime = new HourlyEmployee("Akosua Badu", "S1005", 25.00, 120);
        System.out.println("Hourly worker with no overtime | " + noOvertime);
    }
}

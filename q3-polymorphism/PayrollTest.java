// Agyekum Leslie  Student ID: 22459827  Question 3

public class PayrollTest {
    public static void main(String[] args) {
        System.out.println("=== Question 3: Staff Payroll Polymorphism Test ===");

        Employee[] staff = {
                new Employee("Abena Osei", "STF-001", 4500.00),
                new HourlyEmployee("Kojo Mensah", "STF-002", 25.00, 170),
                new CommissionEmployee("Efua Appiah", "STF-003", 2000.00, 30000.00, 0.08),
                new Intern("Yaw Boateng", "STF-004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Default Bonus (10%%) for %s: GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0]));
        System.out.printf("Custom Bonus (15%%) for %s: GHS %.2f%n%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0], 15.0));

        System.out.println("Employee Descriptions:");
        for (Employee e : staff) {
            System.out.println("- " + Payroll.describe(e));
        }
    }
}



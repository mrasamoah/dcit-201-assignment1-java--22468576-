//Asamoah Kingley Ofosu 22468576 Question 3
public class PayrollTest {

    public static void main(String[] args) {

        Employee[] staff = {

            new Employee("Kelvin Odum", "CA001", 9000),

            new HourlyEmployee("Prince Asare", "CA002", 25, 180),

            new CommissionEmployee("Dennis Kumi", "CA003",
                    2000, 10000, 0.05),

            new Intern("Henry Boateng", "CA004")
        };

        System.out.println("===== EMPLOYEE PAYROLL =====");

        for (Employee employee : staff) {

            System.out.println(employee);

            System.out.println(Payroll.describe(employee));

            System.out.println();
        }

        System.out.println("Total Payroll: GHS "
                + String.format("%.2f", Payroll.totalPayroll(staff)));

        System.out.println();

        System.out.println("10% Bonus for Kelvin: GHS "
                + String.format("%.2f", Payroll.calculateBonus(staff[0])));

        System.out.println("15% Bonus for Kelvin: GHS "
                + String.format("%.2f", Payroll.calculateBonus(staff[0], 15)));
    }
}

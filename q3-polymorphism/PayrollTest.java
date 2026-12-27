// Name: Asare Herbert Henry
// Student ID: 22451786
// Question 3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "S001", 3000),
            new HourlyEmployee("Kofi Boateng", "H002", 20, 170),
            new CommissionEmployee("Esi Owusu", "C003", 1500, 10000, 0.05),
            new Intern("Yaw Darko", "I004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }
        System.out.println("Total payroll: " + Payroll.totalPayroll(staff));
        System.out.println("10% bonus: " + Payroll.calculateBonus(staff[1]));
        System.out.println("15% bonus: " + Payroll.calculateBonus(staff[1], 15));
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
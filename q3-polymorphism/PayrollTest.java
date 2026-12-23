//Nana Kwame Oware Gyekye 22492333 question 3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama", "E001", 5000),
            new HourlyEmployee("Kofi", "E002", 20, 170),
            new CommissionEmployee("Akua", "E003", 3000, 20000, 0.05),
            new Intern("Yaw", "E004")
        };

    for (Employee employee : staff) {
        System.out.println(employee);
    }

    System.out.println("Total payroll: GHS " + Payroll.totalPayroll(staff));
    System.out.println("Default bonus: GHS " + Payroll.calculateBonus(staff[0]));
    System.out.println("15% bonus: GHS " + Payroll.calculateBonus(staff[0], 15));


    for (Employee employee : staff) {
        System.out.println(Payroll.describe(employee));
    }



}
}
//Nana Kwame Oware Gyekye 22492333 question 3

public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee employee : staff) {
            total += employee.calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100.0;
    }


public static String describe(Employee e) {
    if (e instanceof HourlyEmployee hourly) {
        return "Hourly employee worked " + hourly.getHoursWorked() + " hours.";
    }
    if (e instanceof CommissionEmployee commission) {
        return "Commission employee sold GHS " + commission.getSalesTotal();
    }
    if (e instanceof Intern intern) {
        return "Intern is on a fixed amount of GHS " + intern.calculatePay();
    }
    return "Salaried employee has a fixed monthly salary.";
}

}
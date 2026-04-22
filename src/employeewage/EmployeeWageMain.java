package employeewage;

public class EmployeeWageMain {

    public static void main(String[] args) {

        System.out.println("Welcome to Employee Wage Computation Program");

        int isPresent = 1;
        int attendance = (int) (Math.random() * 2);

        int wagePerHour = 20;
        int fullDayHour = 8;
        int dailyWage = 0;

        if (attendance == isPresent) {
            System.out.println("Employee is Present");
            dailyWage = wagePerHour * fullDayHour;
        } else {
            System.out.println("Employee is Absent");
        }

        System.out.println("Daily Employee Wage: " + dailyWage);
    }
}
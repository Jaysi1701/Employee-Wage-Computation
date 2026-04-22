package employeewage;

public class EmployeeWageMain {

    public static void main(String[] args) {

        System.out.println("Welcome to Employee Wage Computation Program");

        int fullTime = 1;
        int partTime = 2;

        int empCheck = (int) (Math.random() * 3);

        int empHrs = 0;
        int wagePerHour = 20;
        int dailyWage;

        if (empCheck == fullTime) {
            empHrs = 8;
            System.out.println("Employee is Full Time");
        } else if (empCheck == partTime) {
            empHrs = 4;
            System.out.println("Employee is Part Time");
        } else {
            empHrs = 0;
            System.out.println("Employee is Absent");
        }

        dailyWage = empHrs * wagePerHour;

        System.out.println("Daily Employee Wage: " + dailyWage);
    }
}
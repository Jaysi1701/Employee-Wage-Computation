package employeewage;

public class EmployeeWageMain {

    public static void main(String[] args) {

        System.out.println("Welcome to Employee Wage Computation Program");

        int empCheck = (int) (Math.random() * 3);

        int empHrs = 0;
        int wagePerHour = 20;
        int dailyWage;

        switch (empCheck) {

            case 1:
                empHrs = 8;
                System.out.println("Employee is Full Time");
                break;

            case 2:
                empHrs = 4;
                System.out.println("Employee is Part Time");
                break;

            default:
                empHrs = 0;
                System.out.println("Employee is Absent");
        }

        dailyWage = empHrs * wagePerHour;

        System.out.println("Daily Employee Wage: " + dailyWage);
    }
}
package employeewage;

public class EmployeeWageMain {

    static final int WAGE_PER_HOUR = 20;
    static final int MAX_WORKING_DAYS = 20;
    static final int MAX_WORKING_HOURS = 100;

    public static void main(String[] args) {

        System.out.println("Welcome to Employee Wage Computation Program");

        computeEmployeeWage();
    }

    public static void computeEmployeeWage() {

        int totalWorkingDays = 0;
        int totalWorkingHours = 0;
        int totalEmpWage = 0;

        while (totalWorkingDays < MAX_WORKING_DAYS &&
                totalWorkingHours < MAX_WORKING_HOURS) {

            totalWorkingDays++;

            int empCheck = (int) (Math.random() * 3);
            int empHrs = 0;

            switch (empCheck) {

                case 1:
                    empHrs = 8;
                    break;

                case 2:
                    empHrs = 4;
                    break;

                default:
                    empHrs = 0;
            }

            totalWorkingHours += empHrs;
            totalEmpWage += empHrs * WAGE_PER_HOUR;
        }

        System.out.println("Total Working Days: " + totalWorkingDays);
        System.out.println("Total Working Hours: " + totalWorkingHours);
        System.out.println("Total Employee Wage: " + totalEmpWage);
    }
}
package employeewage;

public class EmployeeWageMain {

    public static void main(String[] args) {

        System.out.println("Welcome to Employee Wage Computation Program");

        int wagePerHour = 20;
        int totalWorkingDays = 20;
        int totalEmpWage = 0;

        for (int day = 1; day <= totalWorkingDays; day++) {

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

            int dailyWage = empHrs * wagePerHour;
            totalEmpWage += dailyWage;
        }

        System.out.println("Monthly Employee Wage: " + totalEmpWage);
    }
}
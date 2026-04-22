package employeewage;

public class EmployeeWageMain {

    public static void main(String[] args) {

        System.out.println("Welcome to Employee Wage Computation Program");

        computeEmployeeWage("DMart", 20, 20, 100);
        computeEmployeeWage("Reliance", 25, 22, 110);
    }

    public static void computeEmployeeWage(String company,
                                           int wagePerHour,
                                           int maxWorkingDays,
                                           int maxWorkingHours) {

        int totalWorkingDays = 0;
        int totalWorkingHours = 0;
        int totalEmpWage = 0;

        while (totalWorkingDays < maxWorkingDays &&
                totalWorkingHours < maxWorkingHours) {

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
            totalEmpWage += empHrs * wagePerHour;
        }

        System.out.println(company + " Total Wage: " + totalEmpWage);
    }
}
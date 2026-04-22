package employeewage;

public class EmpWageBuilder {

    String company;
    int wagePerHour;
    int maxWorkingDays;
    int maxWorkingHours;
    int totalEmpWage;

    public EmpWageBuilder(String company,
                          int wagePerHour,
                          int maxWorkingDays,
                          int maxWorkingHours) {

        this.company = company;
        this.wagePerHour = wagePerHour;
        this.maxWorkingDays = maxWorkingDays;
        this.maxWorkingHours = maxWorkingHours;
    }

    public void computeEmployeeWage() {

        int totalWorkingDays = 0;
        int totalWorkingHours = 0;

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
    }

    public void printWage() {
        System.out.println(company + " Total Wage: " + totalEmpWage);
    }
}
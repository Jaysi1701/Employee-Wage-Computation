package employeewage;

public class CompanyEmpWage {

    String company;
    int wagePerHour;
    int maxWorkingDays;
    int maxWorkingHours;
    int totalEmpWage;

    public CompanyEmpWage(String company,
                          int wagePerHour,
                          int maxWorkingDays,
                          int maxWorkingHours) {

        this.company = company;
        this.wagePerHour = wagePerHour;
        this.maxWorkingDays = maxWorkingDays;
        this.maxWorkingHours = maxWorkingHours;
    }

    public void setTotalEmpWage(int totalEmpWage) {
        this.totalEmpWage = totalEmpWage;
    }

    public String toString() {
        return company + " Total Wage: " + totalEmpWage;
    }
}
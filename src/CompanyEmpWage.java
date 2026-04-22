package employeewage;

import java.util.ArrayList;

public class CompanyEmpWage {

    String company;
    int wagePerHour;
    int maxWorkingDays;
    int maxWorkingHours;
    int totalEmpWage;

    ArrayList<Integer> dailyWages;

    public CompanyEmpWage(String company,
                          int wagePerHour,
                          int maxWorkingDays,
                          int maxWorkingHours) {

        this.company = company;
        this.wagePerHour = wagePerHour;
        this.maxWorkingDays = maxWorkingDays;
        this.maxWorkingHours = maxWorkingHours;

        dailyWages = new ArrayList<>();
    }

    public void setTotalEmpWage(int totalEmpWage) {
        this.totalEmpWage = totalEmpWage;
    }

    public String toString() {
        return company +
                " Daily Wages: " + dailyWages +
                " Total Wage: " + totalEmpWage;
    }
}
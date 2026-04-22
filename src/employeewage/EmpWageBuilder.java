package employeewage;

import java.util.ArrayList;

public class EmpWageBuilder implements IEmpWageBuilder {

    ArrayList<CompanyEmpWage> companyList;

    public EmpWageBuilder() {
        companyList = new ArrayList<>();
    }

    public void addCompany(String company,
                           int wagePerHour,
                           int maxWorkingDays,
                           int maxWorkingHours) {

        companyList.add(
                new CompanyEmpWage(
                        company,
                        wagePerHour,
                        maxWorkingDays,
                        maxWorkingHours
                )
        );
    }

    public void computeWages() {

        for (CompanyEmpWage company : companyList) {

            int totalWorkingDays = 0;
            int totalWorkingHours = 0;
            int totalEmpWage = 0;

            while (totalWorkingDays < company.maxWorkingDays &&
                    totalWorkingHours < company.maxWorkingHours) {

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

                int dailyWage = empHrs * company.wagePerHour;

                company.dailyWages.add(dailyWage);

                totalWorkingHours += empHrs;
                totalEmpWage += dailyWage;
            }

            company.setTotalEmpWage(totalEmpWage);
            System.out.println(company);
        }
    }

    public int getTotalWage(String companyName) {

        for (CompanyEmpWage company : companyList) {

            if (company.company.equalsIgnoreCase(companyName)) {
                return company.totalEmpWage;
            }
        }

        return 0;
    }
}
package employeewage;

public class EmpWageBuilder implements IEmpWageBuilder {

    CompanyEmpWage[] companyArray;
    int totalCompanies = 0;

    public EmpWageBuilder() {
        companyArray = new CompanyEmpWage[10];
    }

    public void addCompany(String company,
                           int wagePerHour,
                           int maxWorkingDays,
                           int maxWorkingHours) {

        companyArray[totalCompanies] =
                new CompanyEmpWage(company,
                        wagePerHour,
                        maxWorkingDays,
                        maxWorkingHours);

        totalCompanies++;
    }

    public void computeWages() {

        for (int i = 0; i < totalCompanies; i++) {

            CompanyEmpWage company = companyArray[i];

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

                totalWorkingHours += empHrs;
                totalEmpWage += empHrs * company.wagePerHour;
            }

            company.setTotalEmpWage(totalEmpWage);
            System.out.println(company);
        }
    }
}
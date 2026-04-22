package employeewage;

public interface IEmpWageBuilder {

    void addCompany(String company,
                    int wagePerHour,
                    int maxWorkingDays,
                    int maxWorkingHours);

    void computeWages();

    int getTotalWage(String company);
}
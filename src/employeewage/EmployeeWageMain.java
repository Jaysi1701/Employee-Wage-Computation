package employeewage;

public class EmployeeWageMain {

    public static void main(String[] args) {

        System.out.println("Welcome to Employee Wage Computation Program");

        IEmpWageBuilder builder = new EmpWageBuilder();

        builder.addCompany("DMart", 20, 20, 100);
        builder.addCompany("Reliance", 25, 22, 110);
        builder.addCompany("Amazon", 30, 24, 120);

        builder.computeWages();

        System.out.println("DMart Total Wage: " +
                builder.getTotalWage("DMart"));

        System.out.println("Amazon Total Wage: " +
                builder.getTotalWage("Amazon"));
    }
}
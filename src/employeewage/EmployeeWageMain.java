package employeewage;

public class EmployeeWageMain {

    public static void main(String[] args) {

        System.out.println("Welcome to Employee Wage Computation Program");

        EmpWageBuilder dmart =
                new EmpWageBuilder("DMart", 20, 20, 100);

        EmpWageBuilder reliance =
                new EmpWageBuilder("Reliance", 25, 22, 110);

        dmart.computeEmployeeWage();
        reliance.computeEmployeeWage();

        dmart.printWage();
        reliance.printWage();
    }
}
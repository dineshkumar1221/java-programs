
class EmployeeQ1 {
    int employeeId;
    String employeeName;

    EmployeeQ1(int id, String name) {
        employeeId = id;
        employeeName = name;
    }

    protected double calculateSalary() {
        return 20000;
    }
}

class PermanentEmployeeQ1 extends EmployeeQ1 {
    double basicSalary;

    PermanentEmployeeQ1(int id, String name, double salary) {
        super(id, name);
        basicSalary = salary;
    }

    @Override
    protected double calculateSalary() {
        return basicSalary + (basicSalary * 0.20)
                          + (basicSalary * 0.10);
    }
}

class ContractEmployeeQ1 extends EmployeeQ1 {
    int workingDays;
    double dailyWage;

    ContractEmployeeQ1(int id, String name,
                       int days, double wage) {
        super(id, name);
        workingDays = days;
        dailyWage = wage;
    }

    @Override
    protected double calculateSalary() {
        return workingDays * dailyWage;
    }
}

class InternQ1 extends EmployeeQ1 {
    InternQ1(int id, String name) {
        super(id, name);
    }

    @Override
    protected double calculateSalary() {
        return 12000;
    }
}

public class EmployeeSalaryQ1 {
    public static void main(String[] args) {

        EmployeeQ1 e;

        e = new PermanentEmployeeQ1(101, "Arun", 30000);
        System.out.println("Permanent Salary: " + e.calculateSalary());

        e = new ContractEmployeeQ1(102, "Bala", 20, 500);
        System.out.println("Contract Salary: " + e.calculateSalary());

        e = new InternQ1(103, "Kumar");
        System.out.println("Intern Salary: " + e.calculateSalary());
    }
}



oombu da potta
abstract class Employee {

    final int policyCode;
    String name;
    int absentDays;
    double salary;

    Employee(int policyCode, String name, double salary) {
        this.policyCode = policyCode;
        this.name = name;
        this.salary = salary;
    }

    void recordAttendance(int absentDays) {
        this.absentDays = absentDays;
        System.out.println("Attendance Recorded");
    }

    abstract double calculateDeduction();

    void generateReport() {
        System.out.println("Policy Code: " + policyCode);
        System.out.println("Employee Name: " + name);
        System.out.println("Absent Days: " + absentDays);
        System.out.println("Salary Deduction: Rs. " + calculateDeduction());
    }
}


class PermanentEmployee extends Employee {

    PermanentEmployee(int policyCode, String name, double salary) {
        super(policyCode, name, salary);
    }

    @Override
    double calculateDeduction() {
        return (salary / 30) * absentDays;
    }
}


class ContractEmployee extends Employee {

    ContractEmployee(int policyCode, String name, double salary) {
        super(policyCode, name, salary);
    }

    @Override
    double calculateDeduction() {
        return (salary / 26) * absentDays;
    }
}

class AttendanceDemo {

    public static void main(String[] args) {

        PermanentEmployee p =
                new PermanentEmployee(101, "Arun", 30000);

        ContractEmployee c =
                new ContractEmployee(102, "Kumar", 26000);

        System.out.println("PERMANENT EMPLOYEE");
        p.recordAttendance(2);
        p.generateReport();

        System.out.println();

        System.out.println("CONTRACT EMPLOYEE");
        c.recordAttendance(2);
        c.generateReport();
    }
}

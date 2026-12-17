class EmployeePayrollManagement {
    int employeeId;
    String name;
    double salary;

    static int nextId = 1001;
    static int totalEmployees = 0;

    EmployeePayrollManagement(String n, double s) {
        employeeId = nextId++;
        name = n;
        salary = s;
        totalEmployees++;
    }

    void display() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Salary: Rs." + salary);
    }

    static void displayTotalEmployees() {
        System.out.println("Total Employees: " + totalEmployees);
    }

    public static void main(String[] args) {
        EmployeePayrollManagement e1 =
            new EmployeePayrollManagement("Arun", 25000);
        EmployeePayrollManagement e2 =
            new EmployeePayrollManagement("Bala", 30000);
        EmployeePayrollManagement e3 =
            new EmployeePayrollManagement("Charan", 28000);
        EmployeePayrollManagement e4 =
            new EmployeePayrollManagement("Divya", 35000);
        EmployeePayrollManagement e5 =
            new EmployeePayrollManagement("Eswar", 32000);

        e1.display();
        e2.display();
        e3.display();
        e4.display();
        e5.display();

        displayTotalEmployees();
    }
}
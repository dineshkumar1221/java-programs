class Employee {
    int id;
    String name;
    double basicSalary;


    }

    Employee(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }
}

class Manager extends Employee {
    double bonusPercentage;
    int teamSize;

    Manager() {
        super();
        bonusPercentage = 0;
        teamSize = 0;
    }

    Manager(int id, String name, double salary,
            double bonus, int team) {
        super(id, name, salary);
        bonusPercentage = bonus;
        teamSize = team;
    }

    void display() {
        double total = basicSalary +
                       (basicSalary * bonusPercentage / 100);

        System.out.println("Employee ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Bonus Percentage: " + bonusPercentage);
        System.out.println("Team Size: " + teamSize);
        System.out.println("Total Salary: " + total);
        System.out.println();
    }
}

public class EmployeeManager {
    public static void main(String[] args) {

        Manager m1 = new Manager(101, "Arun", 50000, 10, 5);
        Manager m2 = new Manager();

        System.out.println("Manager 1 Details:");
        m1.display();

        System.out.println("Manager 2 Details:");
        m2.display();
    }
}

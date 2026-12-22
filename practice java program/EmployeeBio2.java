
class Employee {
    String name;
    int id;
    String department;
    double salary;

    void display() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Department: " + department);
        System.out.println("Salary: " + salary);
        System.out.println("--------------------------------");
    }
}

public class EmployeeBio2 {
    public static void main(String[] args) {

        Employee s1 = new Employee();
        Employee s2 = new Employee();

        s1.name = "Dinesh";
        s1.id = 7;
        s1.department = "CSE";
        s1.salary = 20000;

        s2.name = "Ajay";
        s2.id = 45;
        s2.department = "CSE";
        s2.salary = 19000;

        s1.display();
        s2.display();
    }
}

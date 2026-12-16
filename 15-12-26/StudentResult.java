
class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    int rollNo;
    String department;

    Student(String name, int age, int rollNo, String department) {
        super(name, age);
        this.rollNo = rollNo;
        this.department = department;
    }

    void display() {
        super.display();
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Department: " + department);
    }
}

class GraduateStudent extends Student {
    double cgpa;
    String thesisTitle;

    GraduateStudent(String name, int age, int rollNo,
                    String department, double cgpa, String thesisTitle) {
        super(name, age, rollNo, department);
        this.cgpa = cgpa;
        this.thesisTitle = thesisTitle;
    }

    String getResult() {
        if (cgpa >= 8.5)
            return "Distinction";
        else if (cgpa >= 7)
            return "First Class";
        else
            return "Pass";
    }

    void display() {
        super.display();
        System.out.println("CGPA: " + cgpa);
        System.out.println("Thesis Title: " + thesisTitle);
        System.out.println("Result: " + getResult());
        System.out.println();
    }
}

public class StudentResult {
    public static void main(String[] args) {

        GraduateStudent s1 =
            new GraduateStudent("Arun", 22, 101, "CSE", 9.2, "AI");

        GraduateStudent s2 =
            new GraduateStudent("Bala", 23, 102, "ECE", 7.5, "Robotics");

        GraduateStudent s3 =
            new GraduateStudent("Kumar", 24, 103, "IT", 6.5, "Cloud Computing");

        System.out.println("Student 1 Details:");
        s1.display();

        System.out.println("Student 2 Details:");
        s2.display();

        System.out.println("Student 3 Details:");
        s3.display();
    }
}

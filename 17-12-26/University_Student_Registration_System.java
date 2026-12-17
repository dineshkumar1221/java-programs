
class Student {
    int studentId;
    String name;

    // Static variable shared by all objects
    static int totalStudents = 0;

    // Constructor
    Student(int id, String n) {
        studentId = id;
        name = n;
        totalStudents++;
    }

    // Display student details
    void display() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + name);
        System.out.println();
    }

    // Static method to get total students
    static void displayTotal() {
        System.out.println("Total Registered Students: " + totalStudents);
    }
}

public class University_Student_Registration_System {
    public static void main(String[] args) {

        // Creating four student objects
        Student s1 = new Student(101, "Arun");
        Student s2 = new Student(102, "Bala");
        Student s3 = new Student(103, "Kumar");
        Student s4 = new Student(104, "Ravi");

        // Display student details
        s1.display();
        s2.display();
        s3.display();
        s4.display();

        // Display total without creating an object
        Student.displayTotal();
    }
}


interface Student {
    void displayname(String name);
    void displayage(int age);
}

class StudentDetails implements Student {

    public void displayname(String name) {
        System.out.println("Name: " + name);
    }

    public void displayage(int age) {
        System.out.println("Age: " + age);
    }
}

public class EgInterface {
    public static void main(String[] args) {

        StudentDetails obj = new StudentDetails();

        obj.displayname("Dinesh");
        obj.displayage(20);
    }
}

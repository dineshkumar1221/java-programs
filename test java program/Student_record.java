import java.util.Scanner;
public class Student_record{
    public static void main(String[]args){
        int reg;
        String name;
        double cgpa;

        Scanner sc=new Scanner(System.in);
        System.out.println("Name:");
        name=sc.next();
        System.out.println("Reg no:");
        reg=sc.nextInt();
        System.out.println("CGPA:");
        cgpa=sc.nextDouble();
        System.out.println("Reg no: "+reg);
        System.out.println("Name: "+name);
        System.out.println("CGPA: "+cgpa);


    }
}
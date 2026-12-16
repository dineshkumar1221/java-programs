import java .util.Scanner;
class Person{

    Scanner sc=new Scanner (System.in);
    String name=sc.nextLine();
}
class Student extends Person{
void display(){
        System.out.print("Name :"+name);
    }
}
public class Stu{
    public static void main (String[]ars){
        Student obj=new Student();
        obj.display();
    }
} 
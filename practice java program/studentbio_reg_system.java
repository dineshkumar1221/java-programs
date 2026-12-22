class student_reg_system{
    String name;
    int rollno;
    String department;

    student_reg_system(){
        name="dinesh";
        rollno=7;
        department="CSE";
    }
    student_reg_system(String n,int r,String d){
        name=n;
        rollno=r;
        department=d;
    }
    void display(){
        System.out.println("Name: "+name);
        System.out.println("Roll No: "+rollno);
        System.out.println("Department: "+department);
    }
}
public class studentbio_reg_system{
    public static void main(String args[]){
        student_reg_system s1 = new student_reg_system();
        student_reg_system s2 = new student_reg_system("Ajay",45,"CSE");
        s1.display();
        System.out.println("---------------------------------------------------");
        s2.display();
    }
}
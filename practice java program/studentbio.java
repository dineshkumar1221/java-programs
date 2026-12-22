class student{
    String name,department;
    int age,roll_no;


    void display(String name,int age,String department,int roll_no){
        System.out.println("name :"+name);
        System.out.println("roll_no:"+roll_no);
        System.out.println("department:"+department);
        System.out.println("age:"+age);
}
}
public class studentbio{
    public static void main(String[]args){
        student s1=new student();
        s1.display("dinesh",45,"cse",20);
        s1.display("ajay",7,"cse",19);
    }
}
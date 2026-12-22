class employee{
    String name;
    int id;
    String department;
    int salary;


    void display (String name,int id,String department,int salary){
        System.out.println("Name: "+name);
        System.out.println("ID: "+id);
        System.out.println("Department: "+department);
        System.out.println("Salary: "+salary);
        System.out.println("---------------------------------------------------");
    }
}
public class employeebio{
    public static void main(String[]args){
        employee s1=new employee();
        employee s2=new employee();
        s1.display("dinesh",45,"cse",20000);
        s2.display("ajay",7,"cse",19000);
    }
}
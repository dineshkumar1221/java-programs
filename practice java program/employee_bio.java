class Employee{
    String name;
    int id;
    String dep;
    double salary;

    Employee(String name,int id,String dep,double salary){
        this.name=name;
        this.id=id;
        this.dep=dep;
        this.salary=salary;


    }
    void display(){
        System.out.println(name);
        System.out.println(id);
        System.out.println(dep);
        System.out.println(salary);
    }
}
public class Employee_bio{
    public static void main(String[]args){
        Employee s1=new Employee("dinesh",45,"cse",50000);
        Employee s2=new Employee("ajay",7,"cse",400000);
        s1.display();
        s2.display();
    }
}
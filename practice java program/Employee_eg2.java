class Employee{
    int id;
    String name;


    Employee(String name,int id){
        this.name=name;
        this.id=id;
    }

    void display(){
        System.out.println("Name:"+name);
        System.out.println("id:"+id);
    }
}
public class Employee_eg2{
    public static void main(String[]args){
        Employee s1=new Employee("harish",63);
        s1.display();
    }
}
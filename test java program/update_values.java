class variables{
    static int num1=10;
     int num2=10;

    void display(){
        int num1=20;
        int num2=20;
        
        System.out.println("Static variable:"+num1);
        System.out.println("local variable:"+num2);
        

    }
}
public class update_values {
    public static void main(String[]args){
        
        variables s1=new variables();
        variables s2=new variables();
        
      
        s1.display();

    }

    
}

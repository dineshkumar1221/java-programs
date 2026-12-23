class variables {
    void show(int num1) {
        System.out.println("Integer: " + num1);
    }

    void show(long num2) {
        System.out.println("Long: " + num2);
    }

    void show(double num3) {
        System.out.println("Double: " + num3);
    }
}

public class Numbers {
    public static void main(String[] args) {
        variables s1 = new variables();

        s1.show(5);        
        s1.show('q');      
        s1.show(10);       
        s1.show(23457);    
        s1.show(235434f);  
        s1.show(54513245235342f);     
    }
}
import java.util.Scanner;
public class Converstion{
    public static void main(String[]args){
        int num;
        Scanner sc=new Scanner(System.in);
        num=sc.nextInt();
        

        String binary = Integer.toBinaryString(num);
        String octal = Integer.toOctalString(num);
        String hex = Integer.toHexString(num);

        System.out.println("Decimal: " + num);
        System.out.println("Binary: " + binary);            
        System.out.println("Octal: " + octal);               
        System.out.println("Hexadecimal: " + hex);         

    }
}
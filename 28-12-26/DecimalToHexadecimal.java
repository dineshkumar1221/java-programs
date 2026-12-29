import java.util.Scanner;
public class DecimalToHexadecimal {
    public static void main(String[]args){
        int a,i,r,num1;
        String num="";
        Scanner sc=new Scanner(System.in);
        a=sc.nextInt();
        for(i=0;a!=0;i++){
            r=(a%16);
            if(r>9){
                num1=r%10;
                r=num1+'A';
                num=(char)r+num;
            }
            else 
            num=r+num;
            a/=16;
           
        }
System.out.print(num);

    }
}

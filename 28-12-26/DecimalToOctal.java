import java.util.Scanner;
public class DecimalToOctal {
    public static void main(String[]args){
        int a,i;
        String num="";
        Scanner sc=new Scanner(System.in);
        a=sc.nextInt();
        for(i=0;a!=0;i++){
            num=(a%8)+num;
            a/=8;
        }

    System.out.print(num);
    }
}

import java.util.Scanner;

public class BinaryToDecimal {
    public static void main(String[]args){
        String a="";
        int m=1,num,i;
        int ans=0;

        Scanner sc=new Scanner(System.in);
        a=sc.nextLine();
        for (i=a.length()-1;i>=0;i--){
            num=a.charAt(i)-'0';
            ans=(m*num)+ans;
            m*=2;

        }
        System.out.print(ans);
    }
}

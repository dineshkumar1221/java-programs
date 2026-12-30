import java.util.Scanner;

public class OctalToHexadecimal {
    public static void main(String[] args) {

        int num,r,n,sum=0,m=1,count=0;

        String sub[]={"000","001","010","011",
"100","101","110","111"};

        String hex[]={"0","1","2","3","4","5","6","7","8","9","A","B","C","D","E","F"};

        Scanner a=new Scanner(System.in);

        num=a.nextInt();

        String bin="";

        while(num>0){
            r=num%10;
            bin=sub[r]+bin;
            num=num/10;
        }

        System.out.println("Binary: "+bin);

        while(bin.length()%4!=0){
            bin="0"+bin;
        }

        String num1=bin,ans="";

        for(int i=num1.length()-1;i>=0;i--){

            n=num1.charAt(i)-'0';

            sum=(m*n)+sum;
            m*=2;

            count++;

            if(count==4){

                ans=hex[sum]+ans;

                count=0;
                sum=0;
                m=1;
            }
        }

        while(ans.length()>1 && ans.charAt(0)=='0'){
            ans=ans.substring(1);
        }

        System.out.println("Hexadecimal: "+ans);
    }
}
import java.util.Scanner;
class primenumber{
    void is_boolean_isprime(int i){
        System.out.println(i);
    }
}
public class Prime_no{
    public static void main(String[]args){
        int num,flag=0;
        Scanner sc=new Scanner(System.in);
        num=sc.nextInt();
        primenumber s1 = new primenumber();
        for(int i=2;i<=num;i++){
            for(int j=2;j<=i/2;j++){
                if(i%j==0){
                    flag=1;
                }
            }
            if(flag==0){
                s1.is_boolean_isprime(i);
            }
            flag=0;
        }

    }
}
import java.util.Scanner;
public class Sum{
    public static void main(String[]args){
        int sum_of=0,i=0;
        Scanner sc=new Scanner(System.in);
        while(i!=-1){
            i=sc.nextInt();
            if (i<0){
                continue;
            }
            else if(i>0){
                sum_of =sum_of + i;
            }
            else if(i==-1){
                break;
            }
        }System.out.print("Sum: "+sum_of);
    }
}
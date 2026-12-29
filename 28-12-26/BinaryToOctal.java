import java.util.Scanner;

public class BinaryToOctal {
    public static void main(String[] args) {

        String a ="", ans ="";
        int m =1, num, sum =0;
        int count =0;

        Scanner sc = new Scanner(System.in);
        a = sc.nextLine();

        for (int i =a.length()-1; i >=0; i--) {

            num = a.charAt(i) - '0';

            sum =sum + (num*m);
            m = m*2;
            count++;

            if (count ==3) {
                ans =sum+ans;

                count =0;
                m =1;
                sum =0;
            }
        }

        if (count >0) {
            ans =sum+ans;
        }

        System.out.println(ans);
    }
}
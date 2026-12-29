


public class binary{
    static void convert(String a, String b){
        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0;
        String res = "";

        while (i >= 0 || j >= 0 || carry != 0) {
            int b1 = (i >= 0) ? a.charAt(i) - '0' : 0;
            int b2 = (j >= 0) ? b.charAt(j) - '0' : 0;
            int sum = b1 + b2 + carry;

            carry = sum /2;
            res = (sum % 2) + res;
            i--;
            j--;
        }

        System.out.print(res);
    }

    public static void main(String[] args){
        String a = "1010";
        String b = "111000";
        binary.convert(a, b);
    }
}
import java.util.Scanner;

public class Distint_ele {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Distinct elements:");
        for (int i = 0; i < n; i++) {
            boolean appearedEarlier = false;

            for (int j = 0; j < i; j++) {
                if (arr[i] == arr[j]) {
                    appearedEarlier = true;
                    break;
                }
            }

            if (!appearedEarlier) {
                System.out.println(arr[i]);
            }
        }

        sc.close();
    }
}
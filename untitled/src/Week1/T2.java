package Week1;
import java.util.Scanner;

public class T2 {
    public static boolean isConsecutiveFour(int[] values) {
        if (values == null || values.length < 4) {
            return false;
        }

        int run = 1;
        for (int i = 1; i < values.length; i++) {
            if (values[i] == values[i - 1]) {
                run++;
                if (run >= 4) {
                    return true;
                }
            } else {
                run = 1;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter input size: ");
        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter integer " + i + ": ");
            a[i] = sc.nextInt();
        }

        boolean result = isConsecutiveFour(a);
        System.out.println("Has consecutive four identical numbers: " + result);
        sc.close();
    }

}

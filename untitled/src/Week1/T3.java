package Week1;

import java.util.Scanner;

public class T3 {
    public static int longestRun(int[] values) {
        if (values == null || values.length == 0) {
            return 0;
        }

        int best = 1;
        int run = 1;

        for (int i = 1; i < values.length; i++) {
            if (values[i] == values[i - 1]) {
                run++;
                if (run > best) {
                    best = run;
                }
            } else {
                run = 1;
            }
        }
        return best;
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

        int result = longestRun(a);
        System.out.println("The length of the longest consecutive run is: " + result);
        sc.close();
    }
}
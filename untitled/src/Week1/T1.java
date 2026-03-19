package Week1;
import java.util.Arrays;
import java.util.Scanner;

public class T1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        double[] a = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Enter value " + i + ": ");
            a[i] = sc.nextDouble();
        }

        System.out.println("Before: " + Arrays.toString(a));
        reverseInPlace(a);
        System.out.println("After: " + Arrays.toString(a));
        sc.close();
    }

        // Reverses the given array in place (modifies the original array)
        public static void reverseInPlace(double[] a){
            int i = 0, j = a.length - 1;
            while (i < j) {
                double tmp = a[i];
                a[i] = a[j];
                a[j] = tmp;
                i++;
                j--;
            }

    }

}
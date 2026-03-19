package Week1;

import java.util.Scanner;

public class T7 {
    public static char gradeFor(int score, int best) {
        if (score >= best - 10) return 'A';
        if (score >= best - 20) return 'B';
        if (score >= best - 30) return 'C';
        if (score >= best - 40) return 'D';
        return 'F';
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of students: ");
        int n = sc.nextInt();
        int[] scores = new int[n];

        System.out.print("Enter " + n + " scores: ");
        int best = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            scores[i] = sc.nextInt();
            if (scores[i] > best) {
                best = scores[i];
            }
        }

        for (int i = 0; i < n; i++) {
            char g = gradeFor(scores[i], best);
            System.out.println("Student " + i + " score is " + scores[i] + " and grade is " + g);
        }
        sc.close();
    }
}
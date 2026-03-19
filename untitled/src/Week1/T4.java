package Week1;

import java.util.Random;

// 秒表类，用于计时
class StopWatch {
    private long startTime;
    private long endTime;

    public StopWatch() {
        startTime = 0;
        endTime = 0;
    }

    public void start() {
        startTime = System.currentTimeMillis();
    }

    public void stop() {
        endTime = System.currentTimeMillis();
    }

    public long getElapsedTime() {
        return endTime - startTime;
    }
}

public class T4 {
    // 选择排序（原地排序）
    public static void selectionSort(int[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < a.length; j++) {
                if (a[j] < a[minIdx]) {
                    minIdx = j;
                }
            }
            int tmp = a[i];
            a[i] = a[minIdx];
            a[minIdx] = tmp;
        }
    }

    public static void main(String[] args) {
        int n = 100000;
        int[] a = new int[n];
        Random r = new Random();
        for (int i = 0; i < n; i++) {
            a[i] = r.nextInt();
        }

        StopWatch sw = new StopWatch();
        sw.start();
        selectionSort(a);
        sw.stop();

        System.out.println("Selection sort of " + n + " integers took " + sw.getElapsedTime() + " ms.");
    }
}
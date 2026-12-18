import java.util.Scanner;

public class Task2 {
    static long calls = 0;

    static long maxar(long[] a, int i) {
        calls++;
        if (i == a.length - 1) return a[i];
        long rest = maxar(a, i + 1);
        return Math.max(a[i], rest);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long[] a = new long[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextLong();
        System.out.println(maxar(a, 0) + " calls: " + calls);
    }
}
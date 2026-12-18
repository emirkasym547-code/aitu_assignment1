import java.util.Scanner;

public class Task7 {
    static long calls = 0;
    static void partitions(int n, int max, String cur) {
        calls++;
        if (n == 0) {
            System.out.println(cur.trim());
            return;
        }
        pick(n, Math.min(max, n), cur);
    }
    static void pick(int n, int p, String cur) {
        if (p < 1) return;
        if (p <= n) partitions(n - p, p, cur + p + " ");
        pick(n, p - 1, cur);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        partitions(n, n, "");
        System.out.println("calls: " + calls);
    }
}
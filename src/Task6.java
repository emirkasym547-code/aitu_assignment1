import java.util.Scanner;

public class Task6 {
    static long moves = 0, calls = 0;
    static void hanoi(int n, char from, char aux, char to) {
        calls++;
        if (n == 0) return;
        hanoi(n - 1, from, to, aux);
        System.out.println("disk " + n + ": " + from + "->" + to);
        moves++;
        hanoi(n - 1, aux, from, to);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        hanoi(n, 'A', 'B', 'C');
        System.out.println("moves: " + moves + " calls: " + calls);
    }
}
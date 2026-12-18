import java.util.Scanner;

/**
 * Task 5. Checking the work done by hand (run it only AFTER doing the trace on paper).
 *
 * Input:  x v    (example: 2112 2)
 * 1) prints the call stack of digitSum(x, 10) from Task 1: every call and every return
 * 2) prints the output of mystery(v + 3)
 */
public class Task5 {

    static long traceCalls = 0;
    static long mysteryCalls = 0;

    /** Same logic as Task1.digitSum, but prints when a call starts and when it returns. */
    static long digitSumTraced(long n, long base, int depth) {
        traceCalls++;
        String indent = "    ".repeat(depth);
        System.out.println(indent + "call digitSum(" + n + ")");
        long result;
        if (n == 0) {
            result = 0;
        } else {
            long lastDigit = Math.abs(n % base);
            result = lastDigit + digitSumTraced(n / base, base, depth + 1);
        }
        System.out.println(indent + "return " + result + " from digitSum(" + n + ")");
        return result;
    }

    /** The function from the assignment. */
    static void mystery(int n) {
        mysteryCalls++;
        if (n <= 0) return;
        System.out.print(n + " ");
        mystery(n - 2);
        System.out.print(n + " ");
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        if (!in.hasNextLong()) { System.out.println("Error: x must be an integer."); return; }
        long x = in.nextLong();
        if (!in.hasNextInt()) { System.out.println("Error: v must be an integer."); return; }
        int v = in.nextInt();
        if (v < -3 || v > 10_000) {
            System.out.println("Error: v + 3 must be between 0 and 10003.");
            return;
        }

        System.out.println("Call stack of digitSum(" + x + ", 10):");
        traceCalls = 0;
        long sum = digitSumTraced(x, 10, 0);
        System.out.println("Result: " + sum + " (calls: " + traceCalls + ")");

        System.out.println();
        System.out.print("mystery(" + (v + 3) + "): ");
        mysteryCalls = 0;
        mystery(v + 3);
        System.out.println();
        System.out.println("(calls: " + mysteryCalls + ")");
    }
}

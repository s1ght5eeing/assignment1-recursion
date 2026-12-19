import java.util.Scanner;

public class Task2{

    static long maxCalls = 0;
    static long readCalls = 0;

    static long findMax(long[] a, int lo, int hi) {
        maxCalls++;
        if (lo == hi) {
            return a[lo];
        }
        int mid = lo + (hi - lo) / 2;
        long leftMax = findMax(a, lo, mid);
        long rightMax = findMax(a, mid + 1, hi);
        return Math.max(leftMax, rightMax);
    }


    static boolean readArray(Scanner in, long[] a, int lo, int hi) {
        readCalls++;
        if (lo > hi) {
            return true;
        }
        if (lo == hi) {
            if (!in.hasNextLong()) {
                return false;
            }
            a[lo] = in.nextLong();
            return true;
        }
        int mid = lo + (hi - lo) / 2;
        return readArray(in, a, lo, mid) && readArray(in, a, mid + 1, hi);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        if (!in.hasNextLong()) {
            System.out.println("Error: the size n must be an integer.");
            return;
        }
        long size = in.nextLong();
        if (size <= 0) {
            System.out.println("Error: the array is empty, it has no maximum.");
            return;
        }
        if (size > 50_000_000) {
            System.out.println("Error: array is too large (max 50 000 000 elements).");
            return;
        }
        long[] a = new long[(int) size];
        if (!readArray(in, a, 0, a.length - 1)) {
            System.out.println("Error: expected " + size + " integers.");
            return;
        }
        maxCalls = 0;
        long max = findMax(a, 0, a.length - 1);
        System.out.println(max + " (calls: " + maxCalls + ")");
    }
}

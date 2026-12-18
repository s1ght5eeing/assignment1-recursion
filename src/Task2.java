import java.util.Scanner;

/**
 * Task 2. Maximum of an array.
 *
 * Input:  n, then n integers   (example: 6 / 3 -7 12 5 12 0  ->  12)
 * Idea:   divide and conquer. The maximum of a[lo..hi] is the bigger of
 *         the maximum of the left half and the maximum of the right half.
 *         Base case: one element, it is the maximum itself.
 *         Splitting in halves keeps the recursion depth about log2(n),
 *         so even an array of 1 000 000 numbers does not overflow the stack.
 */
public class Task2 {

    static long maxCalls = 0;  // calls of findMax
    static long readCalls = 0; // calls of readArray

    static long findMax(long[] a, int lo, int hi) {
        maxCalls++;
        if (lo == hi) {                  // base case: one element
            return a[lo];
        }
        int mid = lo + (hi - lo) / 2;
        long leftMax = findMax(a, lo, mid);
        long rightMax = findMax(a, mid + 1, hi);
        return Math.max(leftMax, rightMax);
    }

    /**
     * Reads a[lo..hi] from the keyboard, left half first, then right half,
     * so the numbers are stored in the same order as they were typed.
     * Returns false if the input ended or a value was not an integer.
     */
    static boolean readArray(Scanner in, long[] a, int lo, int hi) {
        readCalls++;
        if (lo > hi) {                   // empty range: nothing to read
            return true;
        }
        if (lo == hi) {                  // base case: read one number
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

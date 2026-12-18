import java.math.BigInteger;
import java.util.Scanner;

/**
 * Task 4. G(0) = p, G(1) = q, G(n) = G(n-1) + G(n-2), WITHOUT storing results.
 *
 * Input:  p=0 q=1 n=10   (the "p=", "q=", "n=" parts are optional: "0 1 10" also works)
 * Output: 55 (calls: 177)
 *
 * The naive function recomputes the same values again and again, so the number of
 * calls is calls(n) = calls(n-1) + calls(n-2) + 1 = 2 * F(n+1) - 1  (F = Fibonacci).
 * It grows like 1.618^n (exponential).
 *
 * gFast shows how to make it faster: carry the last two values (G(k), G(k+1))
 * in the parameters, so every value is computed once -> only n + 1 calls.
 */
public class Task4 {

    static final int NAIVE_LIMIT = 40; // n = 40 already needs 331 160 281 calls

    static long naiveCalls = 0;
    static long fastCalls = 0;

    /** Naive version: two recursive calls, nothing is stored. */
    static long g(long p, long q, int n) {
        naiveCalls++;
        if (n == 0) return p;
        if (n == 1) return q;
        return Math.addExact(g(p, q, n - 1), g(p, q, n - 2)); // addExact: error on overflow
    }

    /** Fast version: prev = G(k), cur = G(k+1); steps = how many steps are left. */
    static BigInteger gFast(BigInteger prev, BigInteger cur, int steps) {
        fastCalls++;
        if (steps == 0) return prev;
        return gFast(cur, prev.add(cur), steps - 1);
    }

    /** Reads "p=5" or "5" and returns 5. Returns null if it is not a number. */
    static Long readValue(Scanner in) {
        if (!in.hasNext()) return null;
        String token = in.next();
        String number = token.substring(token.indexOf('=') + 1); // indexOf = -1 -> whole token
        try {
            return Long.parseLong(number);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Long p = readValue(in);
        Long q = readValue(in);
        Long nValue = readValue(in);
        if (p == null || q == null || nValue == null) {
            System.out.println("Error: expected three integers, for example: p=0 q=1 n=10");
            return;
        }
        if (nValue < 0) {
            System.out.println("Error: n must be >= 0 (got " + nValue + ").");
            return;
        }
        if (nValue > 100_000) {
            System.out.println("Error: n is too large (max 100 000).");
            return;
        }
        int n = (int) (long) nValue;

        if (n <= NAIVE_LIMIT) {
            naiveCalls = 0;
            try {
                long result = g(p, q, n);
                System.out.println(result + " (calls: " + naiveCalls + ")");
                return;
            } catch (ArithmeticException e) {
                System.out.println("The result does not fit into long, using the fast BigInteger version.");
            }
        } else {
            System.out.println("n > " + NAIVE_LIMIT + ": the naive version would need 2*F(n+1)-1 calls"
                    + " (too slow), using the fast version.");
        }
        fastCalls = 0;
        try {
            BigInteger result = gFast(BigInteger.valueOf(p), BigInteger.valueOf(q), n);
            System.out.println(result + " (fast calls: " + fastCalls + ")");
        } catch (StackOverflowError e) {
            System.out.println("Error: recursion is too deep for n = " + n + ".");
        }
    }
}

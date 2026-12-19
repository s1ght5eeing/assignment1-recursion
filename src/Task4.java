import java.math.BigInteger;
import java.util.Scanner;


public class Task4 {

    static final int NAIVE_LIMIT = 40;

    static long naiveCalls = 0;
    static long fastCalls = 0;

    static long g(long p, long q, int n) {
        naiveCalls++;
        if (n == 0) return p;
        if (n == 1) return q;
        return Math.addExact(g(p, q, n - 1), g(p, q, n - 2));
    }

    static BigInteger gFast(BigInteger prev, BigInteger cur, int steps) {
        fastCalls++;
        if (steps == 0) return prev;
        return gFast(cur, prev.add(cur), steps - 1);
    }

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

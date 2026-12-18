import java.math.BigInteger;
import java.util.Scanner;

/**
 * Task 3. a^n mod m, two recursive ways.
 *
 * Input:  a n m      (example: 3 13 1000  ->  323)
 *
 * powLinear: a^n = a * a^(n-1)                -> n + 1 calls (one per step down to 0)
 * powFast:   a^n = (a^(n/2))^2  (* a if n odd) -> about log2(n) + 2 calls
 */
public class Task3 {

    static long linearCalls = 0;
    static long fastCalls = 0;

    /** (x * y) mod m without overflow, even when m is close to Long.MAX_VALUE. */
    static long mulMod(long x, long y, long m) {
        return BigInteger.valueOf(x).multiply(BigInteger.valueOf(y))
                .mod(BigInteger.valueOf(m)).longValue();
    }

    /** a^n mod m using a^n = a * a^(n-1). Expects 0 <= a < m. */
    static long powLinear(long a, long n, long m) {
        linearCalls++;
        if (n == 0) {
            return 1 % m;               // a^0 = 1 (and 1 mod 1 = 0)
        }
        return mulMod(a, powLinear(a, n - 1, m), m);
    }

    /** a^n mod m using a^n = (a^(n/2))^2, and one more * a if n is odd. Expects 0 <= a < m. */
    static long powFast(long a, long n, long m) {
        fastCalls++;
        if (n == 0) {
            return 1 % m;
        }
        long half = powFast(a, n / 2, m);   // only ONE recursive call
        long result = mulMod(half, half, m);
        if (n % 2 == 1) {
            result = mulMod(result, a, m);
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        if (!in.hasNextLong()) { System.out.println("Error: a must be an integer."); return; }
        long a = in.nextLong();
        if (!in.hasNextLong()) { System.out.println("Error: n must be an integer."); return; }
        long n = in.nextLong();
        if (!in.hasNextLong()) { System.out.println("Error: m must be an integer."); return; }
        long m = in.nextLong();

        if (m <= 0) {
            System.out.println("Error: modulus m must be positive (got " + m + ").");
            return;
        }
        if (n < 0) {
            System.out.println("Error: exponent n must be >= 0 (got " + n + ").");
            return;
        }
        long base = Math.floorMod(a, m);    // works for negative a too

        fastCalls = 0;
        long fast = powFast(base, n, m);

        linearCalls = 0;
        try {
            long linear = powLinear(base, n, m);
            System.out.println(linear);
            System.out.println("powLinear: " + linear + " (calls: " + linearCalls + ")");
        } catch (StackOverflowError e) {
            System.out.println(fast);
            System.out.println("powLinear: StackOverflowError after " + linearCalls
                    + " calls: it needs n + 1 nested calls (n = " + n
                    + "), more than the call stack can hold.");
        }
        System.out.println("powFast:   " + fast + " (calls: " + fastCalls + ")");
    }
}

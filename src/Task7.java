import java.math.BigInteger;
import java.util.Scanner;

public class Task7 {

    static final long NAIVE_LIMIT = 50_000_000L;

    static long calls = 0;

    static long countPaths(int rows, int cols) {
        calls++;
        if (rows == 1 || cols == 1) {
            return 1;
        }
        return countPaths(rows - 1, cols) + countPaths(rows, cols - 1);
    }

    static BigInteger binomial(long n, long k) {
        if (k == 0) return BigInteger.ONE;
        return binomial(n, k - 1).multiply(BigInteger.valueOf(n - k + 1))
                .divide(BigInteger.valueOf(k));
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        if (!in.hasNextLong()) { System.out.println("Error: r must be an integer."); return; }
        long r = in.nextLong();
        if (!in.hasNextLong()) { System.out.println("Error: c must be an integer."); return; }
        long c = in.nextLong();

        if (r <= 0 || c <= 0) {
            System.out.println("0 (a grid with " + r + " x " + c + " cells has no cells, so no paths)");
            return;
        }
        if (r > 100_000 || c > 100_000) {
            System.out.println("Error: r and c must be at most 100 000.");
            return;
        }

        BigInteger exact;
        try {
            exact = binomial(r + c - 2, Math.min(r, c) - 1);
        } catch (StackOverflowError e) {
            System.out.println("Error: the grid is too large to compute.");
            return;
        }

        if (exact.compareTo(BigInteger.valueOf(NAIVE_LIMIT)) <= 0) {
            calls = 0;
            long result = countPaths((int) r, (int) c);
            System.out.println(result + " (calls: " + calls + ")");
        } else {
            System.out.println(exact);
            System.out.println("(the naive recursion would need 2 * " + exact
                    + " - 1 calls - too slow, so the answer was found with C(r+c-2, r-1))");
        }
    }
}

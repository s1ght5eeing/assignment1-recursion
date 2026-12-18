import java.math.BigInteger;
import java.util.Scanner;

/**
 * Task 7, variant v = 2. Number of paths in an r x c grid, moving only right or down
 * (from the top-left cell to the bottom-right cell).
 *
 * Input:  r c     (example: 3 3 -> 6,   3 7 -> 28)
 *
 * Idea: the last step into the corner comes either from the cell above or from the
 * cell on the left, so
 *     paths(r, c) = paths(r - 1, c) + paths(r, c - 1),
 *     paths(1, c) = paths(r, 1) = 1   (a single row or column: only one way).
 *
 * Every call either is a leaf that returns 1, or makes exactly 2 calls. The answer is
 * the number of leaves, so calls = 2 * paths - 1. paths = C(r+c-2, r-1), which grows
 * exponentially (for an n x n grid about 4^n / sqrt(pi*n)).
 */
public class Task7 {

    static final long NAIVE_LIMIT = 50_000_000L; // run the naive version only if paths <= this

    static long calls = 0;

    /** Naive recursive solution (the one required by the task). */
    static long countPaths(int rows, int cols) {
        calls++;
        if (rows == 1 || cols == 1) {      // base case: one row or one column
            return 1;
        }
        return countPaths(rows - 1, cols) + countPaths(rows, cols - 1);
    }

    /**
     * Binomial coefficient C(n, k), recursively: C(n, k) = C(n, k-1) * (n-k+1) / k.
     * Used to know the exact answer (and the number of calls) BEFORE the slow version runs.
     */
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

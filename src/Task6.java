import java.math.BigInteger;
import java.util.Scanner;

public class Task6 {

    static final int PRINT_LIMIT = 20;
    static final int SIMULATE_LIMIT = 25;

    static long calls = 0;
    static long moves = 0;
    static long[] diskMoves;
    static boolean printMoves;

    static void hanoi(int n, char from, char to, char via) {
        calls++;
        if (n == 0) {
            return;
        }
        hanoi(n - 1, from, via, to);
        moves++;
        diskMoves[n]++;
        if (printMoves) {
            System.out.println("disk " + n + ": " + from + " -> " + to);
        }
        hanoi(n - 1, via, to, from);
    }

    static void printDiskMoves(int k, int n) {
        if (k > n) return;
        System.out.println("  disk " + k + " moved " + diskMoves[k] + " times");
        printDiskMoves(k + 1, n);
    }

    static BigInteger movesFormula(int n) {
        if (n == 0) return BigInteger.ZERO;
        return movesFormula(n - 1).shiftLeft(1).add(BigInteger.ONE);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        if (!in.hasNextInt()) {
            System.out.println("Error: n must be an integer.");
            return;
        }
        int n = in.nextInt();
        if (n < 0) {
            System.out.println("Error: the number of disks cannot be negative (got " + n + ").");
            return;
        }
        if (n > SIMULATE_LIMIT) {
            if (n > 5000) {
                System.out.println("Error: n is too large (max 5000).");
                return;
            }
            System.out.println("n > " + SIMULATE_LIMIT + ": too many moves to simulate.");
            System.out.println("Number of moves = 2^n - 1 = " + movesFormula(n));
            return;
        }

        calls = 0;
        moves = 0;
        diskMoves = new long[n + 1];
        printMoves = n <= PRINT_LIMIT;
        if (!printMoves) {
            System.out.println("n > " + PRINT_LIMIT + ": moves are not printed (too many lines).");
        }
        hanoi(n, 'A', 'C', 'B');
        System.out.println(moves);
        System.out.println("(moves: " + moves + ", calls of hanoi: " + calls + ")");
        if (n == 0) {
            System.out.println("No disks, nothing to move.");
            return;
        }
        System.out.println("Moves of each disk:");
        printDiskMoves(1, n);
    }
}

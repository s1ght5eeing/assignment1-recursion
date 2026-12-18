import java.math.BigInteger;
import java.util.Scanner;

/**
 * Task 6. Tower of Hanoi: move n disks from A to C using B.
 *
 * Idea: to move n disks from "from" to "to":
 *   1) move the top n-1 disks from "from" to "via" (using "to"),
 *   2) move disk n (the largest) from "from" to "to",
 *   3) move the n-1 disks from "via" to "to" (using "from").
 * So moves(n) = 2 * moves(n-1) + 1, moves(0) = 0  ->  moves(n) = 2^n - 1.
 * Disk k (1 = smallest) moves 2^(n-k) times.
 */
public class Task6 {

    static final int PRINT_LIMIT = 20;    // 2^20 - 1 = 1 048 575 lines is still OK
    static final int SIMULATE_LIMIT = 25; // above this we only use the formula

    static long calls = 0;     // calls of hanoi
    static long moves = 0;
    static long[] diskMoves;   // diskMoves[k] = how many times disk k moved
    static boolean printMoves;

    static void hanoi(int n, char from, char to, char via) {
        calls++;
        if (n == 0) {                       // base case: nothing to move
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

    /** Prints how many times each disk k..n moved (recursion instead of a loop). */
    static void printDiskMoves(int k, int n) {
        if (k > n) return;
        System.out.println("  disk " + k + " moved " + diskMoves[k] + " times");
        printDiskMoves(k + 1, n);
    }

    /** moves(n) = 2 * moves(n-1) + 1 with BigInteger, for n too large to simulate. */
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

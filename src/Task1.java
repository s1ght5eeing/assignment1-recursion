import java.util.Scanner;


public class Task1 {

    static long calls = 0;

    static long digitSum(long n, long base) {
        calls++;
        if (n == 0) {
            return 0;
        }
        return Math.abs(n % base) + digitSum(n / base, base);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        if (!in.hasNextLong()) {
            System.out.println("Error: n must be an integer.");
            return;
        }
        long n = in.nextLong();
        if (!in.hasNextLong()) {
            System.out.println("Error: base b must be an integer.");
            return;
        }
        long base = in.nextLong();
        if (base < 2) {
            System.out.println("Error: base must be at least 2 (got " + base + ").");
            return;
        }
        calls = 0;
        long result = digitSum(n, base);
        System.out.println(result + " (calls: " + calls + ")");
    }
}

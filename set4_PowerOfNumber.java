import java.util.Scanner;

public class set4_PowerOfNumber {
    static double power(double x, long n) {
        if (n == 0) {
            return 1;
        }
        if (n < 0) {
            return 1.0 / power(x, -n);
        }
        double half = power(x, n / 2);
        if (n % 2 == 0) {
            return half * half;
        } else {
            return x * half * half;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double x = sc.nextDouble();
        long n = sc.nextLong();
        double ans = power(x, n);
        if (ans == (long) ans) {
            System.out.println((long) ans);
        } else {
            System.out.println(ans);
        }
    }
}

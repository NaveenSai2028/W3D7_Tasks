import java.util.Scanner;

public class set7_AutomorphicNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        long sq = n * n;
        long temp = n;
        long mod = 1;
        if (temp == 0) {
            mod = 10;
        }
        while (temp > 0) {
            mod *= 10;
            temp /= 10;
        }
        if (sq % mod == n) {
            System.out.println("Automorphic");
        } else {
            System.out.println("Not Automorphic");
        }
    }
}

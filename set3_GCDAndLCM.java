import java.util.Scanner;

public class set3_GCDAndLCM {
    static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int g = gcd(Math.abs(a), Math.abs(b));
        int l = (g == 0) ? 0 : Math.abs(a * b) / g;
        System.out.println("GCD: " + g);
        System.out.println("LCM: " + l);
    }
}

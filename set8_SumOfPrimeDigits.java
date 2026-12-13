import java.util.Scanner;

public class set8_SumOfPrimeDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long num = Math.abs(sc.nextLong());
        int sum = 0;
        while (num > 0) {
            int digit = (int) (num % 10);
            if (digit == 2 || digit == 3 || digit == 5 || digit == 7) {
                sum += digit;
            }
            num /= 10;
        }
        System.out.println(sum);
    }
}

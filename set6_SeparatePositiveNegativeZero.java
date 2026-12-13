import java.util.Scanner;

public class set6_SeparatePositiveNegativeZero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int pos = 0;
        int neg = 0;
        int zero = 0;
        for (int i = 0; i < n; i++) {
            int val = sc.nextInt();
            if (val > 0) {
                pos++;
            } else if (val < 0) {
                neg++;
            } else {
                zero++;
            }
        }
        System.out.println("Positive = " + pos + ", Negative = " + neg + ", Zero = " + zero);
    }
}

import java.util.Scanner;

public class set8_MaximumDifference {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        if (n < 2) {
            System.out.println(0);
            return;
        }
        int minElement = arr[0];
        int maxDiff = 0;
        for (int i = 1; i < n; i++) {
            if (arr[i] - minElement > maxDiff) {
                maxDiff = arr[i] - minElement;
            }
            if (arr[i] < minElement) {
                minElement = arr[i];
            }
        }
        System.out.println(maxDiff);
    }
}

import java.util.Scanner;

public class set5_GreatestAndSmallestElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int smallest = arr[0];
        int greatest = arr[0];
        for (int i = 1; i < n; i++) {
            if (arr[i] < smallest) {
                smallest = arr[i];
            }
            if (arr[i] > greatest) {
                greatest = arr[i];
            }
        }
        System.out.println("Smallest = " + smallest + ", Greatest = " + greatest);
    }
}

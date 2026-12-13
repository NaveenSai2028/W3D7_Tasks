import java.util.Scanner;

public class set2_MissingNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        int actualSum = 0;
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
            actualSum += arr[i];
        }
        int n = size + 1;
        int expectedSum = n * (n + 1) / 2;
        System.out.println(expectedSum - actualSum);
    }
}

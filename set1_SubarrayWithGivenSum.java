import java.util.Arrays;
import java.util.Scanner;

public class set1_SubarrayWithGivenSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int target = sc.nextInt();
        int left = 0;
        int currentSum = 0;
        for (int right = 0; right < n; right++) {
            currentSum += arr[right];
            while (currentSum > target && left < right) {
                currentSum -= arr[left++];
            }
            if (currentSum == target) {
                int[] sub = Arrays.copyOfRange(arr, left, right + 1);
                System.out.println(Arrays.toString(sub));
                return;
            }
        }
        System.out.println("No subarray found");
    }
}

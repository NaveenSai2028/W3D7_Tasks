import java.util.Arrays;
import java.util.Scanner;

public class set1_RemoveDuplicates {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int uniqueCount = 0;
        for (int i = 0; i < n; i++) {
            boolean found = false;
            for (int j = 0; j < uniqueCount; j++) {
                if (arr[i] == arr[j]) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                arr[uniqueCount++] = arr[i];
            }
        }
        int[] result = Arrays.copyOf(arr, uniqueCount);
        System.out.println(Arrays.toString(result));
    }
}

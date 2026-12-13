import java.util.Scanner;

public class set3_MajorityElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int candidate = 0;
        int count = 0;
        for (int num : arr) {
            if (count == 0) {
                candidate = num;
            }
            count += (num == candidate) ? 1 : -1;
        }
        int freq = 0;
        for (int num : arr) {
            if (num == candidate) {
                freq++;
            }
        }
        if (freq > n / 2) {
            System.out.println(candidate);
        } else {
            System.out.println("No Majority Element");
        }
    }
}

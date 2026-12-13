import java.util.Scanner;

public class set7_FindCelebrityInParty {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] mat = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                mat[i][j] = sc.nextInt();
            }
        }
        int left = 0;
        int right = n - 1;
        while (left < right) {
            if (mat[left][right] == 1) {
                left++;
            } else {
                right--;
            }
        }
        int candidate = left;
        for (int i = 0; i < n; i++) {
            if (i != candidate) {
                if (mat[candidate][i] == 1 || mat[i][candidate] == 0) {
                    System.out.println("No Celebrity");
                    return;
                }
            }
        }
        System.out.println("Celebrity = " + candidate);
    }
}

import java.util.Scanner;

public class set3_TransposeAndSymmetricMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int[][] mat = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                mat[i][j] = sc.nextInt();
            }
        }
        int[][] trans = new int[cols][rows];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                trans[j][i] = mat[i][j];
            }
        }
        System.out.println("Transpose:");
        for (int i = 0; i < cols; i++) {
            for (int j = 0; j < rows; j++) {
                System.out.print(trans[i][j] + (j < rows - 1 ? " " : ""));
            }
            System.out.println();
        }
        boolean symmetric = (rows == cols);
        if (symmetric) {
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    if (mat[i][j] != trans[i][j]) {
                        symmetric = false;
                        break;
                    }
                }
                if (!symmetric) break;
            }
        }
        System.out.println("Symmetric: " + (symmetric ? "Yes" : "No"));
    }
}

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class set8_NQueensProblem {
    static boolean isSafe(char[][] board, int row, int col, int n) {
        for (int i = 0; i < row; i++) {
            if (board[i][col] == 'Q') {
                return false;
            }
        }
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 'Q') {
                return false;
            }
        }
        for (int i = row - 1, j = col + 1; i >= 0 && j < n; i--, j++) {
            if (board[i][j] == 'Q') {
                return false;
            }
        }
        return true;
    }

    static void solve(int row, char[][] board, List<List<String>> solutions, int n) {
        if (row == n) {
            List<String> config = new ArrayList<>();
            for (char[] r : board) {
                config.add(new String(r));
            }
            solutions.add(config);
            return;
        }
        for (int col = 0; col < n; col++) {
            if (isSafe(board, row, col, n)) {
                board[row][col] = 'Q';
                solve(row + 1, board, solutions, n);
                board[row][col] = '.';
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        char[][] board = new char[n][n];
        for (char[] r : board) {
            Arrays.fill(r, '.');
        }
        List<List<String>> solutions = new ArrayList<>();
        solve(0, board, solutions, n);
        if (solutions.isEmpty()) {
            System.out.println("No Solution");
        } else {
            for (List<String> sol : solutions) {
                for (String rowStr : sol) {
                    System.out.println(rowStr);
                }
                System.out.println();
            }
        }
        System.out.println("Total Solutions = " + solutions.size());
    }
}

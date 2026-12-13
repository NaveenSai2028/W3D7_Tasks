import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class set8_GenerateAllValidParentheses {
    static void generate(int open, int close, int max, String current, List<String> result) {
        if (current.length() == max * 2) {
            result.add(current);
            return;
        }
        if (open < max) {
            generate(open + 1, close, max, current + "(", result);
        }
        if (close < open) {
            generate(open, close + 1, max, current + ")", result);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<String> result = new ArrayList<>();
        generate(0, 0, n, "", result);
        System.out.println(String.join(", ", result));
    }
}

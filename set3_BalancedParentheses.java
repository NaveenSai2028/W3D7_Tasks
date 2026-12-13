import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class set3_BalancedParentheses {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String expr = sc.nextLine();
        Deque<Character> stack = new ArrayDeque<>();
        boolean balanced = true;
        for (char c : expr.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            } else if (c == ')' || c == '}' || c == ']') {
                if (stack.isEmpty()) {
                    balanced = false;
                    break;
                }
                char top = stack.pop();
                if ((c == ')' && top != '(') || (c == '}' && top != '{') || (c == ']' && top != '[')) {
                    balanced = false;
                    break;
                }
            }
        }
        if (!stack.isEmpty()) {
            balanced = false;
        }
        System.out.println(balanced ? "Balanced" : "Not Balanced");
    }
}

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class set4_WordBreakProblem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int dictSize = sc.nextInt();
        Set<String> dict = new HashSet<>();
        for (int i = 0; i < dictSize; i++) {
            dict.add(sc.next());
        }
        boolean[] dp = new boolean[s.length() + 1];
        dp[0] = true;
        for (int i = 1; i <= s.length(); i++) {
            for (int j = 0; j < i; j++) {
                if (dp[j] && dict.contains(s.substring(j, i))) {
                    dp[i] = true;
                    break;
                }
            }
        }
        System.out.println(dp[s.length()]);
    }
}

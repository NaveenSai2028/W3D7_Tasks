import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class set6_StringPermutations {
    static void permute(String str, String ans, List<String> result) {
        if (str.isEmpty()) {
            result.add(ans);
            return;
        }
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            String remaining = str.substring(0, i) + str.substring(i + 1);
            permute(remaining, ans + ch, result);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        List<String> result = new ArrayList<>();
        permute(s, "", result);
        System.out.println(String.join(", ", result));
    }
}

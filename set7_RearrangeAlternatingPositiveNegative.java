import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class set7_RearrangeAlternatingPositiveNegative {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Integer> pos = new ArrayList<>();
        List<Integer> neg = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int val = sc.nextInt();
            if (val >= 0) {
                pos.add(val);
            } else {
                neg.add(val);
            }
        }
        int[] res = new int[n];
        int i = 0, p = 0, q = 0;
        while (p < pos.size() && q < neg.size()) {
            res[i++] = pos.get(p++);
            res[i++] = neg.get(q++);
        }
        while (p < pos.size()) {
            res[i++] = pos.get(p++);
        }
        while (q < neg.size()) {
            res[i++] = neg.get(q++);
        }
        System.out.println(Arrays.toString(res));
    }
}

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class set6_SortArrayByFrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Integer> list = new ArrayList<>();
        Map<Integer, Integer> freq = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int val = sc.nextInt();
            list.add(val);
            freq.put(val, freq.getOrDefault(val, 0) + 1);
        }
        list.sort((a, b) -> {
            int cmp = freq.get(a) - freq.get(b);
            if (cmp != 0) {
                return cmp;
            }
            return a - b;
        });
        int[] res = new int[n];
        for (int i = 0; i < n; i++) {
            res[i] = list.get(i);
        }
        System.out.println(Arrays.toString(res));
    }
}

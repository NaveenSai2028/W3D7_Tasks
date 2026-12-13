import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class set5_FindPairsWithGivenDifference {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        Set<Integer> set = new LinkedHashSet<>();
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            set.add(arr[i]);
        }
        int diff = sc.nextInt();
        List<String> pairs = new ArrayList<>();
        Set<String> seen = new LinkedHashSet<>();
        for (int num : set) {
            if (set.contains(num + diff)) {
                String pair = "(" + num + ", " + (num + diff) + ")";
                if (seen.add(pair)) {
                    pairs.add(pair);
                }
            }
        }
        System.out.println(String.join(", ", pairs));
    }
}

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class set5_IntersectionOfTwoArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        Set<Integer> set1 = new HashSet<>();
        for (int i = 0; i < n1; i++) {
            set1.add(sc.nextInt());
        }
        int n2 = sc.nextInt();
        Set<Integer> resultSet = new LinkedHashSet<>();
        for (int i = 0; i < n2; i++) {
            int val = sc.nextInt();
            if (set1.contains(val)) {
                resultSet.add(val);
            }
        }
        List<Integer> res = new ArrayList<>(resultSet);
        System.out.println(res);
    }
}

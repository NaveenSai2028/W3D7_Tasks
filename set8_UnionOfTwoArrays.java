import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class set8_UnionOfTwoArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        Set<Integer> unionSet = new LinkedHashSet<>();
        for (int i = 0; i < n1; i++) {
            unionSet.add(sc.nextInt());
        }
        int n2 = sc.nextInt();
        for (int i = 0; i < n2; i++) {
            unionSet.add(sc.nextInt());
        }
        List<Integer> res = new ArrayList<>(unionSet);
        System.out.println(res);
    }
}

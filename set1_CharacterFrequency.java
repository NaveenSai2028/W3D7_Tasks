import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class set1_CharacterFrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        Map<Character, Integer> freq = new LinkedHashMap<>();
        for (char c : str.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }
        int count = 0;
        for (Map.Entry<Character, Integer> entry : freq.entrySet()) {
            System.out.print(entry.getKey() + "=" + entry.getValue());
            if (++count < freq.size()) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }
}

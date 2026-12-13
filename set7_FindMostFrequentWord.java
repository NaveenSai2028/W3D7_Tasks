import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class set7_FindMostFrequentWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().toLowerCase().replaceAll("[^a-z0-9\\s]", " ");
        String[] words = line.trim().split("\\s+");
        Map<String, Integer> freq = new HashMap<>();
        for (String w : words) {
            if (!w.isEmpty()) {
                freq.put(w, freq.getOrDefault(w, 0) + 1);
            }
        }
        String bestWord = "";
        int maxCount = 0;
        for (Map.Entry<String, Integer> entry : freq.entrySet()) {
            String word = entry.getKey();
            int count = entry.getValue();
            if (count > maxCount || (count == maxCount && word.compareTo(bestWord) < 0)) {
                maxCount = count;
                bestWord = word;
            }
        }
        System.out.println(bestWord);
    }
}

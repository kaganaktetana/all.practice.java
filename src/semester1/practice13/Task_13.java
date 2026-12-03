package semester1.practice13;

import java.util.HashMap;
import java.util.Map;

public class Task_13 {
    public static void main(String[] args) {

        String text = "Java це мова і Java це інструмент і Java це круто";

        String[] words = text.toLowerCase().split(" ");

        HashMap<String, Integer> frequency = new HashMap<>();

        for (String word : words) {
            frequency.put(word, frequency.getOrDefault(word, 0) + 1);
        }

        String mostFrequent = "";
        int maxCount = 0;

        System.out.println("Частота слів:");

        for (Map.Entry<String, Integer> entry : frequency.entrySet()) {

            System.out.println(entry.getKey() + ": " + entry.getValue());

            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                mostFrequent = entry.getKey();
            }
        }

        System.out.println("\nНайчастіше слово: "
                + mostFrequent + " (" + maxCount + " разів)");
    }
}

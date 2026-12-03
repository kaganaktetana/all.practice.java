package semester1.practice13;

import java.util.HashMap;
import java.util.Locale;

public class Task_04 {

    public static String translate(HashMap<String, String> dict,
                                   String word) {

        if (word == null) {
            return "Невідомо";
        }

        String normalized = word.trim().toLowerCase(Locale.ROOT);

        return dict.getOrDefault(normalized, "Переклад не знайдено");
    }

    public static void main(String[] args) {

        HashMap<String, String> dict = new HashMap<>();

        dict.put("apple", "яблуко");
        dict.put("book", "книга");
        dict.put("house", "будинок");
        dict.put("water", "вода");
        dict.put("sun", "сонце");
        dict.put("cat", "кіт");

        System.out.println(translate(dict, "Apple"));
        System.out.println(translate(dict, "  BOOK  "));
        System.out.println(translate(dict, "unknown"));
        System.out.println(translate(dict, null));
    }
}

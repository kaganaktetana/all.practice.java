package semester1.practice13;

import java.util.HashMap;

public class Task_14 {

    public static HashMap<Character, Integer> countChars(String text) {

        HashMap<Character, Integer> chars = new HashMap<>();

        text = text.toLowerCase();

        for (char ch : text.toCharArray()) {

            if (!Character.isWhitespace(ch)) {
                chars.put(ch, chars.getOrDefault(ch, 0) + 1);
            }
        }

        return chars;
    }

    public static boolean areAnagrams(String a, String b) {

        return countChars(a).equals(countChars(b));
    }

    public static void main(String[] args) {

        System.out.println("Частота літер у слові listen: "
                + countChars("listen"));

        System.out.println("\nlisten і silent: "
                + areAnagrams("listen", "silent"));

        System.out.println("Java і avaj: "
                + areAnagrams("Java", "avaj"));

        System.out.println("hello і world: "
                + areAnagrams("hello", "world"));
    }
}

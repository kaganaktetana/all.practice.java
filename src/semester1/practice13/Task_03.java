package semester1.practice13;

import java.util.HashMap;

public class Task_03 {
    public static void main(String[] args) {

        HashMap<String, String> settings = new HashMap<>();

        settings.put("theme", "dark");
        settings.put("lang", "uk");

        System.out.println("putIfAbsent theme: "
                + settings.putIfAbsent("theme", "light"));

        System.out.println("putIfAbsent fontSize: "
                + settings.putIfAbsent("fontSize", "14"));

        System.out.println("Мапа після putIfAbsent: " + settings);

        System.out.println("replace lang: "
                + settings.replace("lang", "en"));

        System.out.println("replace missingKey: "
                + settings.replace("missingKey", "123"));

        System.out.println("Фінальні налаштування: " + settings);
    }
}

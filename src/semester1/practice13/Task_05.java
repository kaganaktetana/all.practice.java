package semester1.practice13;

import java.util.HashMap;

public class Task_05 {

    public static String login(HashMap<String, String> db,
                               String user, String pass) {

        if (!db.containsKey(user)) {
            return "Користувача не знайдено";
        }

        if (db.get(user).equals(pass)) {
            return "Вхід успішний";
        }

        return "Невірний пароль";
    }

    public static void main(String[] args) {

        HashMap<String, String> credentials = new HashMap<>();

        credentials.put("admin", "12345");
        credentials.put("user1", "qwerty");
        credentials.put("user2", "abc123");
        credentials.put("user3", "pass2026");

        System.out.println(login(credentials, "admin", "12345"));
        System.out.println(login(credentials, "user1", "wrong"));
        System.out.println(login(credentials, "unknown", "12345"));
    }
}

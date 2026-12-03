package semester1.practice13;

import java.util.HashMap;

public class Task_06 {

    public static void addPoints(HashMap<String, Integer> map,
                                 String client, int points) {

        if (points > 0) {
            map.put(client, map.getOrDefault(client, 0) + points);
        }
    }

    public static boolean spendPoints(HashMap<String, Integer> map,
                                      String client, int cost) {

        int currentPoints = map.getOrDefault(client, 0);

        if (cost > 0 && currentPoints >= cost) {
            map.put(client, currentPoints - cost);
            return true;
        }

        return false;
    }

    public static void main(String[] args) {

        HashMap<String, Integer> bonuses = new HashMap<>();

        addPoints(bonuses, "Анна", 100);
        System.out.println("Після першого нарахування: " + bonuses);

        addPoints(bonuses, "Анна", 50);
        System.out.println("Після повторного нарахування: " + bonuses);

        addPoints(bonuses, "Олег", 200);
        System.out.println("Новий клієнт: " + bonuses);

        System.out.println("Списання 80 балів: "
                + spendPoints(bonuses, "Анна", 80));

        System.out.println("Списання 500 балів: "
                + spendPoints(bonuses, "Анна", 500));

        System.out.println("Фінальні бонуси: " + bonuses);
    }
}

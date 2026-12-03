package semester1.practice13;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.ConcurrentModificationException;

public class Task_10 {
    public static void main(String[] args) {

        HashMap<String, Integer> stock = new HashMap<>();

        stock.put("Хліб", 10);
        stock.put("Молоко", 0);
        stock.put("Сир", 5);
        stock.put("Кава", 0);
        stock.put("Цукор", 8);
        stock.put("Чай", 12);

        System.out.println("Початковий склад: " + stock);

        String removedKey = null;
        Integer removedValue = null;

        try {
            for (String k : stock.keySet()) {

                removedKey = k;
                removedValue = stock.get(k);

                stock.remove(k);
            }

        } catch (ConcurrentModificationException e) {
            System.out.println("\nПомилка ConcurrentModificationException!");
            System.out.println("Не можна видаляти елементи під час такого обходу.");
        }

        // Відновлюємо елемент для правильного очищення
        if (removedKey != null) {
            stock.put(removedKey, removedValue);
        }

        System.out.println("\nСклад перед очищенням: " + stock);

        Iterator<Map.Entry<String, Integer>> it =
                stock.entrySet().iterator();

        while (it.hasNext()) {

            Map.Entry<String, Integer> entry = it.next();

            if (entry.getValue() <= 0) {
                it.remove();
            }
        }

        System.out.println("\nСклад після очищення: " + stock);
    }
}

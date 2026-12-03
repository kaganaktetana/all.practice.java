package semester1.practice13;

import java.util.HashMap;
import java.util.Map;

public class Task_18 {

    public static boolean canFulfillOrder(
            HashMap<String, Integer> warehouse,
            HashMap<String, Integer> order) {

        for (Map.Entry<String, Integer> entry : order.entrySet()) {

            String item = entry.getKey();
            int needed = entry.getValue();

            if (warehouse.getOrDefault(item, 0) < needed) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        HashMap<String, Integer> warehouse = new HashMap<>();
        HashMap<String, Integer> order = new HashMap<>();

        warehouse.put("Хліб", 20);
        warehouse.put("Молоко", 10);
        warehouse.put("Сир", 5);
        warehouse.put("Кава", 3);

        order.put("Хліб", 5);
        order.put("Молоко", 4);
        order.put("Кава", 2);

        if (canFulfillOrder(warehouse, order)) {

            System.out.println("Замовлення можна виконати!");

            for (Map.Entry<String, Integer> entry : order.entrySet()) {

                String item = entry.getKey();
                int needed = entry.getValue();

                warehouse.put(item, warehouse.get(item) - needed);
            }

            System.out.println("Залишки після замовлення: " + warehouse);

        } else {

            System.out.println("Замовлення неможливо виконати.");
            System.out.println("Не вистачає товарів:");

            for (Map.Entry<String, Integer> entry : order.entrySet()) {

                String item = entry.getKey();
                int needed = entry.getValue();
                int available = warehouse.getOrDefault(item, 0);

                if (available < needed) {
                    System.out.println(item + ": потрібно " + needed
                            + ", є " + available);
                }
            }
        }
    }
}

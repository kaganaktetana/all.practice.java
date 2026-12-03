package semester1.practice13;

import java.util.HashMap;

public class Task_17 {

    public static HashMap<String, Integer> mergeStocks(
            HashMap<String, Integer> a,
            HashMap<String, Integer> b) {

        HashMap<String, Integer> result = new HashMap<>(a);

        for (String item : b.keySet()) {
            result.put(
                    item,
                    result.getOrDefault(item, 0) + b.get(item)
            );
        }

        return result;
    }

    public static void main(String[] args) {

        HashMap<String, Integer> warehouseA = new HashMap<>();
        HashMap<String, Integer> warehouseB = new HashMap<>();

        warehouseA.put("Хліб", 20);
        warehouseA.put("Молоко", 15);
        warehouseA.put("Сир", 10);

        warehouseB.put("Хліб", 30);
        warehouseB.put("Молоко", 5);
        warehouseB.put("Кава", 12);

        HashMap<String, Integer> merged =
                mergeStocks(warehouseA, warehouseB);

        System.out.println("Склад A: " + warehouseA);
        System.out.println("Склад B: " + warehouseB);
        System.out.println("Об'єднаний склад: " + merged);
    }
}

package semester1.practice13;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Task_29 {

    public static boolean craftItem(
            HashMap<String, Integer> inv,
            HashMap<String, Integer> recipe) {

        // Спочатку перевіряємо наявність усіх інгредієнтів
        for (Map.Entry<String, Integer> entry : recipe.entrySet()) {

            String item = entry.getKey();
            int needed = entry.getValue();

            if (inv.getOrDefault(item, 0) < needed) {
                return false;
            }
        }

        // Якщо всього вистачає, списуємо інгредієнти
        for (Map.Entry<String, Integer> entry : recipe.entrySet()) {

            String item = entry.getKey();
            int needed = entry.getValue();

            inv.put(item, inv.get(item) - needed);
        }

        // Видаляємо предмети з нульовою кількістю
        Iterator<Map.Entry<String, Integer>> it =
                inv.entrySet().iterator();

        while (it.hasNext()) {

            Map.Entry<String, Integer> entry = it.next();

            if (entry.getValue() == 0) {
                it.remove();
            }
        }

        return true;
    }

    public static void main(String[] args) {

        HashMap<String, Integer> inventory = new HashMap<>();

        inventory.put("Wood", 5);
        inventory.put("Iron", 3);
        inventory.put("Coal", 2);

        HashMap<String, Integer> swordRecipe = new HashMap<>();

        swordRecipe.put("Iron", 2);
        swordRecipe.put("Wood", 1);

        System.out.println("Початковий інвентар: " + inventory);

        boolean firstCraft = craftItem(inventory, swordRecipe);

        System.out.println("\nПерший крафт: " + firstCraft);
        System.out.println("Інвентар: " + inventory);

        boolean secondCraft = craftItem(inventory, swordRecipe);

        System.out.println("\nДругий крафт: " + secondCraft);
        System.out.println("Інвентар: " + inventory);
    }
}

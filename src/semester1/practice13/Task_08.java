package semester1.practice13;

import java.util.HashMap;
import java.util.Map;

public class Task_08 {
    public static void main(String[] args) {

        HashMap<String, Double> menu = new HashMap<>();

        menu.put("Піца", 180.0);
        menu.put("Бургер", 120.0);
        menu.put("Салат", 95.0);
        menu.put("Паста", 150.0);
        menu.put("Кава", 60.0);
        menu.put("Десерт", 85.0);

        String mostExpensive = "";
        String cheapest = "";

        double maxPrice = Double.MIN_VALUE;
        double minPrice = Double.MAX_VALUE;
        double sum = 0;

        for (Map.Entry<String, Double> entry : menu.entrySet()) {

            String dish = entry.getKey();
            double price = entry.getValue();

            if (price > maxPrice) {
                maxPrice = price;
                mostExpensive = dish;
            }

            if (price < minPrice) {
                minPrice = price;
                cheapest = dish;
            }

            sum += price;
        }

        double average = sum / menu.size();

        System.out.println("Найдорожча страва: "
                + mostExpensive + " — " + maxPrice + " грн");

        System.out.println("Найдешевша страва: "
                + cheapest + " — " + minPrice + " грн");

        System.out.println("Середня ціна: " + average + " грн");
    }
}

package semester1.practice13;

import java.util.HashMap;
import java.util.Map;

public class Task_09 {

    public static void applyPercentChange(HashMap<String, Double> prices,
                                          double percent) {

        for (Map.Entry<String, Double> entry : prices.entrySet()) {

            double oldPrice = entry.getValue();

            double newPrice = oldPrice * (1 + percent / 100.0);

            entry.setValue(newPrice);
        }
    }

    public static void main(String[] args) {

        HashMap<String, Double> prices = new HashMap<>();

        prices.put("Хліб", 30.0);
        prices.put("Молоко", 45.0);
        prices.put("Сир", 120.0);
        prices.put("Кава", 150.0);
        prices.put("Шоколад", 60.0);

        System.out.println("Початкові ціни: " + prices);

        applyPercentChange(prices, 10);

        System.out.println("Після підвищення на 10%: " + prices);

        applyPercentChange(prices, -5);

        System.out.println("Після зниження на 5%: " + prices);
    }
}

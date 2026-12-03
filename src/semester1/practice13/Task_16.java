package semester1.practice13;

import java.util.HashMap;
import java.util.Map;

public class Task_16 {
    public static void main(String[] args) {

        String[] categories = {
                "Їжа", "Техніка", "Їжа", "Одяг", "Техніка", "Їжа"
        };

        double[] amounts = {
                250.0, 12000.0, 180.5, 1500.0, 4500.0, 320.0
        };

        HashMap<String, Double> totalByCategory = new HashMap<>();

        for (int i = 0; i < categories.length; i++) {

            String cat = categories[i];
            double amount = amounts[i];

            totalByCategory.put(
                    cat,
                    totalByCategory.getOrDefault(cat, 0.0) + amount
            );
        }

        System.out.println("Витрати за категоріями:");

        String maxCategory = "";
        double maxAmount = 0;

        for (Map.Entry<String, Double> entry : totalByCategory.entrySet()) {

            System.out.println(entry.getKey() + ": "
                    + entry.getValue() + " грн");

            if (entry.getValue() > maxAmount) {
                maxAmount = entry.getValue();
                maxCategory = entry.getKey();
            }
        }

        System.out.println("\nНайбільші витрати: " + maxCategory);
        System.out.println("Сума: " + maxAmount + " грн");
    }
}

package semester1.practice13;

import java.util.HashMap;

public class Task_02 {

    public static double convertToUah(HashMap<String, Double> rates,
                                      String currency, double amount) {

        if (!rates.containsKey(currency)) {
            System.out.println("Попередження: такої валюти немає!");
            return 0.0;
        }

        return amount * rates.get(currency);
    }

    public static void main(String[] args) {

        HashMap<String, Double> currencyRates = new HashMap<>();

        currencyRates.put("USD", 41.2);
        currencyRates.put("EUR", 44.8);
        currencyRates.put("GBP", 52.1);

        System.out.println("100 USD = "
                + convertToUah(currencyRates, "USD", 100) + " грн");

        System.out.println("50 EUR = "
                + convertToUah(currencyRates, "EUR", 50) + " грн");

        System.out.println("PLN: "
                + currencyRates.getOrDefault("PLN", 0.0));

        System.out.println("Чи є курс 44.8: "
                + currencyRates.containsValue(44.8));
    }
}

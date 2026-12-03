package semester1.practice13;

import java.util.HashMap;

public class Task_11 {

    public static HashMap<String, Integer> filterPassed(
            HashMap<String, Integer> all, int minScore) {

        HashMap<String, Integer> passed = new HashMap<>();

        for (HashMap.Entry<String, Integer> entry : all.entrySet()) {
            if (entry.getValue() >= minScore) {
                passed.put(entry.getKey(), entry.getValue());
            }
        }

        return passed;
    }

    public static void main(String[] args) {

        HashMap<String, Integer> results = new HashMap<>();

        results.put("Іваненко", 85);
        results.put("Петренко", 45);
        results.put("Сидоренко", 72);
        results.put("Коваленко", 58);
        results.put("Шевченко", 90);
        results.put("Бондаренко", 63);
        results.put("Мельник", 40);

        HashMap<String, Integer> passed = filterPassed(results, 60);

        System.out.println("Кількість усіх студентів: " + results.size());

        System.out.println("\nСтуденти, які склали іспит:");

        for (HashMap.Entry<String, Integer> entry : passed.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        System.out.println("Кількість тих, хто склав: " + passed.size());
    }
}

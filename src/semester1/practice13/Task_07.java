package semester1.practice13;

import java.util.HashMap;
import java.util.Map;

public class Task_07 {
    public static void main(String[] args) {

        HashMap<String, Integer> grades = new HashMap<>();

        grades.put("Математика", 95);
        grades.put("Інформатика", 90);
        grades.put("Англійська", 85);
        grades.put("Історія", 88);
        grades.put("Фізика", 92);

        System.out.println("Назви предметів:");

        for (String subject : grades.keySet()) {
            System.out.println(subject);
        }

        int sum = 0;

        for (int grade : grades.values()) {
            sum += grade;
        }

        double average = (double) sum / grades.size();

        System.out.println("\nСума балів: " + sum);
        System.out.println("Середній бал: " + average);

        System.out.println("\nТаблиця оцінок:");

        for (Map.Entry<String, Integer> entry : grades.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}

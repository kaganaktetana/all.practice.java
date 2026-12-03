package semester1.practice13;

import java.util.HashMap;

public class Task_01 {
    public static void main(String[] args) {

        HashMap<String, String> phoneBook = new HashMap<>();

        phoneBook.put("Олег", "0671112233");
        phoneBook.put("Анна", "0672223344");
        phoneBook.put("Максим", "0673334455");
        phoneBook.put("Ірина", "0674445566");

        System.out.println("Телефон Анни: " + phoneBook.get("Анна"));
        System.out.println("Телефон Тараса: " + phoneBook.get("Тарас"));

        phoneBook.put("Олег", "0991112233");
        phoneBook.remove("Максим");

        System.out.println("Кількість контактів: " + phoneBook.size());
        System.out.println("Телефонна книга: " + phoneBook);
    }
}

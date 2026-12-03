package semester1.practice13;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Task_30 {

    static class Product {

        private String name;
        private double price;

        public Product(String name, double price) {
            this.name = name;
            this.price = price;
        }

        public double getPrice() {
            return price;
        }

        @Override
        public String toString() {
            return name + " — " + price + " грн";
        }
    }

    static class ProductCatalog {

        private HashMap<String, Product> products =
                new HashMap<>();

        public void addProduct(String id, Product product) {
            products.put(id, product);
        }

        public HashMap<String, Product> getProductsCopy() {
            return new HashMap<>(products);
        }

        public void removeExpensive(double maxPrice) {

            Iterator<Map.Entry<String, Product>> it =
                    products.entrySet().iterator();

            while (it.hasNext()) {

                Map.Entry<String, Product> entry = it.next();

                if (entry.getValue().getPrice() > maxPrice) {
                    it.remove();
                }
            }
        }
    }

    abstract static class Shape {

        public abstract double getArea();
    }

    static class Circle extends Shape {

        private double radius;

        public Circle(double radius) {
            this.radius = radius;
        }

        @Override
        public double getArea() {
            return Math.PI * radius * radius;
        }
    }

    static class Rectangle extends Shape {

        private double width;
        private double height;

        public Rectangle(double width, double height) {
            this.width = width;
            this.height = height;
        }

        @Override
        public double getArea() {
            return width * height;
        }
    }

    public static void runFinalSummary() {

        // 1. Створення каталогу товарів
        ProductCatalog catalog = new ProductCatalog();

        catalog.addProduct("P1", new Product("Хліб", 30));
        catalog.addProduct("P2", new Product("Молоко", 45));
        catalog.addProduct("P3", new Product("Ноутбук", 30000));

        // 2. Частотний лічильник
        HashMap<String, Integer> frequency = new HashMap<>();

        String[] items = {
                "Хліб", "Молоко", "Хліб", "Кава", "Хліб"
        };

        for (String item : items) {
            frequency.put(
                    item,
                    frequency.getOrDefault(item, 0) + 1
            );
        }

        System.out.println("Частота товарів: " + frequency);

        // 3. Обхід каталогу через entrySet()
        System.out.println("\nКаталог товарів:");

        for (Map.Entry<String, Product> entry
                : catalog.getProductsCopy().entrySet()) {

            System.out.println(entry.getKey() + ": "
                    + entry.getValue());
        }

        // 4. Безпечне видалення дорогих товарів
        catalog.removeExpensive(1000);

        System.out.println("\nКаталог після видалення:");

        System.out.println(catalog.getProductsCopy());

        // 5. Перевірка захисної копії
        HashMap<String, Product> copy =
                catalog.getProductsCopy();

        copy.clear();

        System.out.println("\nОригінальний каталог після очищення копії:");
        System.out.println(catalog.getProductsCopy());

        // 6. Поліморфізм через HashMap
        HashMap<String, Shape> shapes = new HashMap<>();

        shapes.put("Circle", new Circle(3));
        shapes.put("Rectangle", new Rectangle(4, 5));

        System.out.println("\nПлощі фігур:");

        for (Map.Entry<String, Shape> entry
                : shapes.entrySet()) {

            System.out.println(entry.getKey() + ": "
                    + entry.getValue().getArea());
        }
    }

    public static void main(String[] args) {
        runFinalSummary();
    }
}

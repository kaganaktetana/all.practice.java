package semester1.practice13;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Task_22 {

    static class Product {

        private String sku;
        private String name;
        private double price;

        public Product(String sku, String name, double price) {
            this.sku = sku;
            this.name = name;
            this.price = price;
        }

        public String getSku() {
            return sku;
        }

        public String getName() {
            return name;
        }

        public double getPrice() {
            return price;
        }

        @Override
        public String toString() {
            return name + " (" + sku + "), " + price + " грн";
        }
    }

    static class StoreCatalog {

        private HashMap<String, Product> productsBySku =
                new HashMap<>();

        public boolean addProduct(Product p) {

            if (p == null || productsBySku.containsKey(p.getSku())) {
                return false;
            }

            productsBySku.put(p.getSku(), p);
            return true;
        }

        public Product findBySku(String sku) {
            return productsBySku.get(sku);
        }

        public void removeExpensive(double maxPrice) {

            Iterator<Map.Entry<String, Product>> it =
                    productsBySku.entrySet().iterator();

            while (it.hasNext()) {

                Map.Entry<String, Product> entry = it.next();

                if (entry.getValue().getPrice() > maxPrice) {
                    it.remove();
                }
            }
        }

        public double getAveragePrice() {

            if (productsBySku.isEmpty()) {
                return 0.0;
            }

            double sum = 0;

            for (Product p : productsBySku.values()) {
                sum += p.getPrice();
            }

            return sum / productsBySku.size();
        }

        public void showProducts() {
            for (Product p : productsBySku.values()) {
                System.out.println(p);
            }
        }
    }

    public static void main(String[] args) {

        StoreCatalog catalog = new StoreCatalog();

        System.out.println("Додавання товарів:");

        System.out.println(catalog.addProduct(
                new Product("P001", "Ноутбук", 30000)));

        System.out.println(catalog.addProduct(
                new Product("P002", "Мишка", 500)));

        System.out.println(catalog.addProduct(
                new Product("P003", "Клавіатура", 1500)));

        System.out.println(catalog.addProduct(
                new Product("P004", "Монітор", 12000)));

        System.out.println("Повторне додавання P001: "
                + catalog.addProduct(
                new Product("P001", "Інший ноутбук", 25000)));

        System.out.println("\nПошук товару P002:");
        System.out.println(catalog.findBySku("P002"));

        System.out.println("\nСередня ціна: "
                + catalog.getAveragePrice());

        catalog.removeExpensive(10000);

        System.out.println("\nТовари після видалення дорогих:");
        catalog.showProducts();

        System.out.println("Нова середня ціна: "
                + catalog.getAveragePrice());
    }
}

package semester1.practice09;

public class Task_15 {

    public static class DeliveryAddress {
        private final String city;
        private final String street;
        private final int postOfficeNumber;

        public DeliveryAddress(String city, String street, int postOfficeNumber) {
            if (city == null ||  city.trim().isEmpty() || street == null || street.trim().isEmpty() || postOfficeNumber <= 0) {
                throw new IllegalArgumentException("Некоректні дані адреси");
            }
            this.city = city;
            this.street = street;
            this.postOfficeNumber = postOfficeNumber;
        }

        @Override
        public String toString() {
            return city + ", " + street + ", відділення №" + postOfficeNumber;
        }
    }

    public static class ParcelOrder {
        private final String orderId;
        private double weightKg;
        private DeliveryAddress destination;
        private boolean shipped;

        public ParcelOrder(String orderId, double weightKg, DeliveryAddress destination) {
            if (orderId == null || orderId.trim().isEmpty() || weightKg <= 0 || destination == null) {
                throw new IllegalArgumentException("Помилка створення замовлення: перевірте дані");
            }
            this.orderId = orderId;
            this.weightKg = weightKg;
            this.destination = destination;
            this.shipped = false;
        }

        public boolean changeDestination(DeliveryAddress newAddress) {
            if (shipped || newAddress == null) {
                return false;
            }
            this.destination = newAddress;
            return true;
        }

        public void markAsShipped() {
            this.shipped = true;
        }

        @Override
        public String toString() {
            String status = shipped ? "відправлено" : "очікує відправки";
            return "Замовлення [" + orderId + "] | Вага: " + weightKg + " кг | Адреса: " + destination + " | Статус: " + status;
        }
    }

    public static void main(String[] args) {
        DeliveryAddress lvivAddr = new DeliveryAddress("Львів", "вул. Шевченка", 12);
        DeliveryAddress kyivAddr = new DeliveryAddress("Київ", "вул. Хрещатик", 5);
        DeliveryAddress odesaAddr = new DeliveryAddress("Одеса", "вул. Дерибасівська", 8);

        ParcelOrder order = new ParcelOrder("ORD-001", 3.5, lvivAddr);
        System.out.println("Створено замовлення:");
        System.out.println(order);

        System.out.println("\nСпроба змінити адресу до відправки:");
        if (order.changeDestination(kyivAddr)) {
            System.out.println("Адресу успішно змінено.");
        } else {
            System.out.println("Не вдалося змінити адресу.");
        }
        System.out.println(order);

        System.out.println("\nВідправляємо посилку...");
        order.markAsShipped();
        System.out.println(order);

        System.out.println("\nСпроба змінити адресу після відправки:");
        if (order.changeDestination(odesaAddr)) {
            System.out.println("Адресу успішно змінено.");
        } else {
            System.out.println("Помилка: посилка вже в дорозі, адресу змінити не можна.");
        }
    }
}
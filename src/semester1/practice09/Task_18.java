package semester1.practice09;

public class Task_18 {

    public static class OrderItem {
        private final String productName;
        private final double unitPrice;
        private int quantity;

        public OrderItem(String productName,
                         double unitPrice,
                         int quantity) {
            this.productName = productName;
            this.unitPrice = Math.max(0, unitPrice);
            this.quantity = Math.max(0, quantity);
        }

        public double getItemTotal() {
            return unitPrice * quantity;
        }

        public void increaseQuantity(int amount) {
            if (amount > 0) {
                quantity += amount;
            }
        }

        public String getProductName() {
            return productName;
        }

        @Override
        public String toString() {
            return productName + " | " +
                    unitPrice + " x " + quantity +
                    " = " + getItemTotal() + " UAH";
        }
    }

    public static class ShoppingOrder {
        private final OrderItem[] items;
        private int itemCount;

        public ShoppingOrder() {
            items = new OrderItem[10];
            itemCount = 0;
        }

        public void addItem(String name, double price, int qty) {
            if (name == null || name.isBlank() ||
                    price < 0 || qty <= 0) {
                System.out.println("Invalid product data!");
                return;
            }

            for (int i = 0; i < itemCount; i++) {
                if (items[i].getProductName().equalsIgnoreCase(name)) {
                    items[i].increaseQuantity(qty);
                    return;
                }
            }

            if (itemCount < items.length) {
                items[itemCount] = new OrderItem(name, price, qty);
                itemCount++;
            } else {
                System.out.println("Order is full!");
            }
        }

        public double calculateGrandTotal() {
            double total = 0;

            for (int i = 0; i < itemCount; i++) {
                total += items[i].getItemTotal();
            }

            return total;
        }

        @Override
        public String toString() {
            StringBuilder receipt = new StringBuilder();

            receipt.append("========== RECEIPT ==========\n");

            for (int i = 0; i < itemCount; i++) {
                receipt.append(items[i]).append("\n");
            }

            receipt.append("-----------------------------\n");
            receipt.append("TOTAL: ")
                    .append(calculateGrandTotal())
                    .append(" UAH\n");
            receipt.append("=============================");

            return receipt.toString();
        }
    }

    public static void main(String[] args) {

        ShoppingOrder order = new ShoppingOrder();

        order.addItem("Milk", 40, 2);
        order.addItem("Bread", 25, 1);
        order.addItem("Cheese", 120, 1);
        order.addItem("Milk", 40, 1);

        System.out.println(order);
    }
}

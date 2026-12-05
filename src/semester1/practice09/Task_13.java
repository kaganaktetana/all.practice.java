package semester1.practice09;

public class Task_13 {

    public static class BankAccount {
        private final String iban;
        private double balance;

        public BankAccount(String iban, double balance) {
            this.iban = iban;
            this.balance = Math.max(0, balance);
        }

        public void deposit(double amount) {
            if (amount > 0) {
                balance += amount;
            }
        }

        public boolean withdraw(double amount) {
            if (amount > 0 && balance >= amount) {
                balance -= amount;
                return true;
            }

            return false;
        }

        @Override
        public String toString() {
            return "IBAN: " + iban +
                    ", balance: " + balance;
        }
    }

    public static class PlasticCard {
        private final String cardNumber;
        private final String expiryDate;
        private boolean blocked;
        private final BankAccount linkedAccount;

        public PlasticCard(String cardNumber,
                           String expiryDate,
                           BankAccount linkedAccount) {
            this.cardNumber = cardNumber;
            this.expiryDate = expiryDate;
            this.linkedAccount = linkedAccount;
            this.blocked = false;
        }

        public boolean payAtTerminal(double amount) {
            if (blocked) {
                return false;
            }

            return linkedAccount.withdraw(amount);
        }

        public void block() {
            blocked = true;
        }

        public void unblock() {
            blocked = false;
        }

        @Override
        public String toString() {
            return "Card: " + cardNumber +
                    ", expiry: " + expiryDate +
                    ", blocked: " + blocked;
        }
    }

    // =============== MAIN METHOD ===============

    public static void main(String[] args) {

        System.out.println("===== TASK 13 =====");
        System.out.println("BANK ACCOUNT AND PLASTIC CARD");

        // Створюємо спільний сімейний рахунок
        BankAccount familyAccount =
                new BankAccount("UA123456789", 10000);

        // Дві картки прив'язані до одного рахунку
        PlasticCard card1 =
                new PlasticCard("1111-2222-3333-4444",
                        "12/28", familyAccount);

        PlasticCard card2 =
                new PlasticCard("5555-6666-7777-8888",
                        "06/29", familyAccount);

        System.out.println("\nInitial account:");
        System.out.println(familyAccount);

        System.out.println("\nCards:");
        System.out.println(card1);
        System.out.println(card2);

        // Оплата першою карткою
        System.out.println("\nPayment using card 1: 1500");

        if (card1.payAtTerminal(1500)) {
            System.out.println("Payment successful!");
        } else {
            System.out.println("Payment failed!");
        }

        System.out.println(familyAccount);

        // Оплата другою карткою
        System.out.println("\nPayment using card 2: 2000");

        if (card2.payAtTerminal(2000)) {
            System.out.println("Payment successful!");
        } else {
            System.out.println("Payment failed!");
        }

        System.out.println(familyAccount);

        // Блокуємо першу картку
        System.out.println("\nBlocking card 1...");
        card1.block();

        System.out.println("Payment using blocked card:");

        if (card1.payAtTerminal(500)) {
            System.out.println("Payment successful!");
        } else {
            System.out.println("Payment rejected! Card is blocked.");
        }

        // Поповнення рахунку
        System.out.println("\nDepositing 3000...");
        familyAccount.deposit(3000);

        System.out.println(familyAccount);

        // Розблоковуємо картку
        card1.unblock();

        System.out.println("\nCard 1 unblocked!");
        System.out.println(card1);

        System.out.println("\n===== FINAL ACCOUNT BALANCE =====");
        System.out.println(familyAccount);
    }
}

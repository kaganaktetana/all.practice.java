package semester1.practice09;
public class Task_06 {

    static class HighSecuritySafe {
        private int pinCode;
        private double storedCash;
        private int failedAttempts;
        private boolean permanentlyBlocked;

        // Конструктор
        public HighSecuritySafe(int pinCode, double storedCash) {
            this.pinCode = pinCode;
            this.storedCash = Math.max(0, storedCash);
            this.failedAttempts = 0;
            this.permanentlyBlocked = false;
        }

        // Перевірка доступу
        private boolean checkAccess(int enteredPin) {

            if (permanentlyBlocked) {
                System.out.println("Сейф заблокований назавжди!");
                return false;
            }

            if (enteredPin != pinCode) {
                failedAttempts++;

                System.out.println("Неправильний PIN! Спроба: "
                        + failedAttempts + "/3");

                if (failedAttempts >= 3) {
                    permanentlyBlocked = true;
                    System.out.println("УВАГА! Сейф заблоковано назавжди!");
                }

                return false;
            }

            failedAttempts = 0;
            return true;
        }

        // Покласти гроші
        public void putCash(int pin, double amount) {

            if (!checkAccess(pin)) {
                return;
            }

            if (amount <= 0) {
                System.out.println("Сума повинна бути більшою за 0!");
                return;
            }

            storedCash += amount;
            System.out.printf("Успішно покладено %.2f грн%n", amount);
        }

        // Зняти гроші
        public void takeCash(int pin, double amount) {

            if (!checkAccess(pin)) {
                return;
            }

            if (amount <= 0) {
                System.out.println("Сума повинна бути більшою за 0!");
                return;
            }

            if (amount > storedCash) {
                System.out.println("Недостатньо грошей у сейфі!");
                return;
            }

            storedCash -= amount;
            System.out.printf("Успішно знято %.2f грн%n", amount);
        }

        @Override
        public String toString() {
            return String.format(
                    "HighSecuritySafe[Баланс: %.2f грн, Невдалі спроби: %d, Заблокований: %s]",
                    storedCash,
                    failedAttempts,
                    permanentlyBlocked ? "Так" : "Ні"
            );
        }
    }

    public static void main(String[] args) {

        System.out.println("========== TASK 06: HIGH SECURITY SAFE ==========");

        HighSecuritySafe safe = new HighSecuritySafe(1234, 5000);

        System.out.println("\nПочатковий стан:");
        System.out.println(safe);

        System.out.println("\n1. Додавання грошей:");
        safe.putCash(1234, 1000);

        System.out.println("\n2. Зняття грошей:");
        safe.takeCash(1234, 1500);

        System.out.println("\n3. Неправильні спроби введення PIN:");

        safe.putCash(1111, 500);
        safe.putCash(2222, 500);
        safe.putCash(3333, 500);

        System.out.println("\n4. Спроба доступу після блокування:");
        safe.takeCash(1234, 500);

        System.out.println("\nФінальний стан сейфа:");
        System.out.println(safe);

        System.out.println("=================================================");
    }
}

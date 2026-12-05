package semester1.practice09;

public class Task_11 {

    // Клас акумулятора
    static class Battery {
        private int capacityMah;
        private int chargePercent;

        public Battery(int capacityMah, int chargePercent) {
            this.capacityMah = Math.max(1, capacityMah);
            this.chargePercent = Math.max(0, Math.min(100, chargePercent));
        }

        public void drain(int percent) {
            chargePercent = Math.max(0, chargePercent - percent);
        }

        public void charge(int percent) {
            chargePercent = Math.min(100, chargePercent + percent);
        }

        public int getChargePercent() {
            return chargePercent;
        }

        @Override
        public String toString() {
            return "Battery[Ємність: " + capacityMah +
                    " mAh, Заряд: " + chargePercent + "%]";
        }
    }

    // Клас дисплея
    static class Display {
        private double diagonalInches;
        private int brightnessPercent;

        public Display(double diagonalInches, int brightnessPercent) {
            this.diagonalInches = Math.max(1, diagonalInches);
            this.brightnessPercent =
                    Math.max(10, Math.min(100, brightnessPercent));
        }

        public int getBrightnessPercent() {
            return brightnessPercent;
        }

        public void setBrightnessPercent(int brightnessPercent) {
            this.brightnessPercent =
                    Math.max(10, Math.min(100, brightnessPercent));
        }

        @Override
        public String toString() {
            return "Display[Діагональ: " + diagonalInches +
                    "\", Яскравість: " + brightnessPercent + "%]";
        }
    }

    // Клас смартфона
    static class SmartDevice {
        private final Battery battery;
        private final Display display;
        private boolean poweredOn;

        public SmartDevice(Battery battery, Display display) {
            this.battery = battery;
            this.display = display;
            this.poweredOn = battery != null &&
                    display != null &&
                    battery.getChargePercent() > 0;
        }

        // Перегляд відео
        public void watchVideo(int minutes) {

            if (!poweredOn) {
                System.out.println("Пристрій вимкнений!");
                return;
            }

            if (minutes <= 0) {
                System.out.println("Некоректна тривалість відео!");
                return;
            }

            int percentPer10Minutes;

            if (display.getBrightnessPercent() > 70) {
                percentPer10Minutes = 2;
            } else {
                percentPer10Minutes = 1;
            }

            int periods = (minutes + 9) / 10;
            int batteryLoss = periods * percentPer10Minutes;

            battery.drain(batteryLoss);

            if (battery.getChargePercent() == 0) {
                poweredOn = false;
                System.out.println("Батарея розрядилася! Пристрій вимкнено.");
            } else {
                System.out.println("Відео переглянуто: " +
                        minutes + " хв.");
            }
        }

        public void chargeDevice(int percent) {
            battery.charge(percent);

            if (battery.getChargePercent() > 0) {
                poweredOn = true;
            }
        }

        @Override
        public String toString() {
            return "SmartDevice {\n" +
                    "  " + battery + "\n" +
                    "  " + display + "\n" +
                    "  Стан пристрою: " +
                    (poweredOn ? "Увімкнений" : "Вимкнений") +
                    "\n}";
        }
    }

    public static void main(String[] args) {

        System.out.println("========== TASK 11: SMART DEVICE ==========");

        Battery battery = new Battery(5000, 80);
        Display display = new Display(6.7, 90);

        SmartDevice phone = new SmartDevice(battery, display);

        System.out.println("\nПочатковий стан:");
        System.out.println(phone);

        System.out.println("\nПерегляд відео 30 хвилин:");
        phone.watchVideo(30);
        System.out.println(phone);

        System.out.println("\nЗменшуємо яскравість до 50%:");
        display.setBrightnessPercent(50);
        System.out.println(phone);

        System.out.println("\nПерегляд відео 20 хвилин:");
        phone.watchVideo(20);
        System.out.println(phone);

        System.out.println("\nЗаряджаємо телефон на 20%:");
        phone.chargeDevice(20);
        System.out.println(phone);

        System.out.println("============================================");
    }
}

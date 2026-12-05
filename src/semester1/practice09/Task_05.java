package semester1.practice09;
public class Task_05 {

    // Незмінний клас RGB-кольору
    static class RgbColor {
        private final int red;
        private final int green;
        private final int blue;

        // Перевірка значення кольору
        private static int clamp(int val) {
            return Math.max(0, Math.min(255, val));
        }

        // Конструктор
        public RgbColor(int red, int green, int blue) {
            this.red = clamp(red);
            this.green = clamp(green);
            this.blue = clamp(blue);
        }

        // Перетворення у HEX
        public String toHex() {
            return String.format("#%02X%02X%02X",
                    red, green, blue);
        }

        // Інверсія кольору
        public RgbColor invert() {
            return new RgbColor(
                    255 - red,
                    255 - green,
                    255 - blue
            );
        }

        // Змішування двох кольорів
        public RgbColor mixWith(RgbColor other) {
            if (other == null) {
                return this;
            }

            return new RgbColor(
                    (red + other.red) / 2,
                    (green + other.green) / 2,
                    (blue + other.blue) / 2
            );
        }

        @Override
        public String toString() {
            return String.format(
                    "RgbColor[R=%d, G=%d, B=%d, HEX=%s]",
                    red, green, blue, toHex()
            );
        }
    }

    public static void main(String[] args) {

        System.out.println("========== TASK 05: RGB COLOR ==========");

        RgbColor color1 = new RgbColor(255, 100, 50);
        RgbColor color2 = new RgbColor(0, 150, 200);

        System.out.println("\nПерший колір:");
        System.out.println(color1);

        System.out.println("\nДругий колір:");
        System.out.println(color2);

        System.out.println("\nІнверсія першого кольору:");
        System.out.println(color1.invert());

        System.out.println("\nЗмішування кольорів:");
        System.out.println(color1.mixWith(color2));

        System.out.println("\nПеревірка обмеження значень:");
        RgbColor testColor = new RgbColor(300, -20, 128);
        System.out.println(testColor);

        System.out.println("========================================");
    }
}

package semester1.practice09;


public class Task_09 {

    // Клас точки на площині
    static class Point2D {
        private double x;
        private double y;

        public Point2D(double x, double y) {
            this.x = x;
            this.y = y;
        }

        public double getX() {
            return x;
        }

        public double getY() {
            return y;
        }

        // Обчислення відстані між точками
        public double distanceTo(Point2D other) {
            double dx = this.x - other.x;
            double dy = this.y - other.y;

            return Math.sqrt(dx * dx + dy * dy);
        }

        @Override
        public String toString() {
            return String.format("(%.2f; %.2f)", x, y);
        }
    }

    // Коло через композицію
    static class CompositeCircle {
        private double radius;
        private final Point2D center;

        public CompositeCircle(double centerX, double centerY,
                               double radius) {
            this.center = new Point2D(centerX, centerY);

            if (radius <= 0) {
                this.radius = 1.0;
            } else {
                this.radius = radius;
            }
        }

        public boolean containsPoint(Point2D p) {
            if (p == null) {
                return false;
            }

            return center.distanceTo(p) <= radius;
        }

        public double getArea() {
            return Math.PI * radius * radius;
        }

        public double getRadius() {
            return radius;
        }

        @Override
        public String toString() {
            return String.format(
                    "CompositeCircle[Центр: %s, Радіус: %.2f, Площа: %.2f]",
                    center, radius, getArea()
            );
        }
    }

    public static void main(String[] args) {

        System.out.println("========== TASK 09: COMPOSITE CIRCLE ==========");

        // Створення точок
        Point2D point1 = new Point2D(3, 4);
        Point2D point2 = new Point2D(6, 8);
        Point2D point3 = new Point2D(10, 10);

        // Створення кола
        CompositeCircle circle = new CompositeCircle(3, 4, 5);

        System.out.println("\nІнформація про коло:");
        System.out.println(circle);

        System.out.println("\nПеревірка належності точок колу:");

        System.out.println("Точка " + point1 + ": " +
                circle.containsPoint(point1));

        System.out.println("Точка " + point2 + ": " +
                circle.containsPoint(point2));

        System.out.println("Точка " + point3 + ": " +
                circle.containsPoint(point3));

        System.out.println("\nПлоща кола:");
        System.out.printf("%.2f%n", circle.getArea());

        System.out.println("\nВідстань між точками:");
        System.out.printf("%.2f%n", point1.distanceTo(point2));

        System.out.println("================================================");
    }
}

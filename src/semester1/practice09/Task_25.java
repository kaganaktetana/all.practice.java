package semester1.practice09;

public class Task_25 {

    public static abstract class AbstractShape {
        private String color;

        public AbstractShape(String color) {
            this.color = color;
        }

        public abstract double getArea();

        public abstract double getPerimeter();

        @Override
        public String toString() {
            return "Color: " + color +
                    ", Area: " + getArea() +
                    ", Perimeter: " + getPerimeter();
        }
    }

    public static class CircleShape extends AbstractShape {
        private double radius;

        public CircleShape(String color, double radius) {
            super(color);
            this.radius = Math.max(0, radius);
        }

        @Override
        public double getArea() {
            return Math.PI * radius * radius;
        }

        @Override
        public double getPerimeter() {
            return 2 * Math.PI * radius;
        }
    }

    public static class RectangleShape extends AbstractShape {
        private double width;
        private double height;

        public RectangleShape(String color,
                              double width, double height) {
            super(color);
            this.width = Math.max(0, width);
            this.height = Math.max(0, height);
        }

        @Override
        public double getArea() {
            return width * height;
        }

        @Override
        public double getPerimeter() {
            return 2 * (width + height);
        }
    }

    public static void main(String[] args) {

        CircleShape circle = new CircleShape("Red", 5);

        RectangleShape rectangle =
                new RectangleShape("Blue", 4, 6);

        System.out.println("===== CIRCLE =====");
        System.out.println(circle);

        System.out.println();

        System.out.println("===== RECTANGLE =====");
        System.out.println(rectangle);
    }
}

package semester1.practice13;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Task_23 {

    abstract static class Shape {

        private String id;

        public Shape(String id) {
            this.id = id;
        }

        public String getId() {
            return id;
        }

        public abstract double getArea();
    }

    static class Circle extends Shape {

        private double radius;

        public Circle(String id, double radius) {
            super(id);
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

        public Rectangle(String id, double width, double height) {
            super(id);
            this.width = width;
            this.height = height;
        }

        @Override
        public double getArea() {
            return width * height;
        }
    }

    public static void main(String[] args) {

        HashMap<String, Shape> canvas = new HashMap<>();

        canvas.put("C-1", new Circle("C-1", 3));
        canvas.put("C-2", new Circle("C-2", 2));
        canvas.put("R-1", new Rectangle("R-1", 5, 4));
        canvas.put("R-2", new Rectangle("R-2", 3, 3));

        Shape found = canvas.get("C-1");

        if (found != null) {
            System.out.printf("Площа C-1: %.2f%n", found.getArea());
        }

        double totalArea = 0;

        for (Shape shape : canvas.values()) {
            totalArea += shape.getArea();
        }

        System.out.printf("Сумарна площа: %.2f%n", totalArea);

        Iterator<Map.Entry<String, Shape>> it =
                canvas.entrySet().iterator();

        while (it.hasNext()) {

            Map.Entry<String, Shape> entry = it.next();

            if (entry.getValue().getArea() < 15.0) {
                it.remove();
            }
        }

        System.out.println("\nФігури після видалення:");

        for (Map.Entry<String, Shape> entry : canvas.entrySet()) {
            System.out.printf("%s: площа %.2f%n",
                    entry.getKey(), entry.getValue().getArea());
        }
    }
}

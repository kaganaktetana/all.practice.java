package semester1.practice09;

public class Task_17 {

    public static class Point2D {
        private double x;
        private double y;

        public Point2D(double x, double y) {
            this.x = x;
            this.y = y;
        }

        public double distanceTo(Point2D other) {
            double dx = x - other.x;
            double dy = y - other.y;

            return Math.sqrt(dx * dx + dy * dy);
        }

        @Override
        public String toString() {
            return "(" + x + "; " + y + ")";
        }
    }

    public static class Polyline {
        private final Point2D[] vertices;
        private int count;

        public Polyline(int capacity) {
            vertices = new Point2D[Math.max(0, capacity)];
            count = 0;
        }

        public void addVertex(double x, double y) {
            if (count < vertices.length) {
                vertices[count] = new Point2D(x, y);
                count++;
            } else {
                System.out.println("Polyline is full!");
            }
        }

        public double getTotalLength() {
            double total = 0;

            for (int i = 0; i < count - 1; i++) {
                total += vertices[i].distanceTo(vertices[i + 1]);
            }

            return total;
        }

        public double getClosedPerimeter() {
            if (count < 2) {
                return 0;
            }

            return getTotalLength() +
                    vertices[count - 1].distanceTo(vertices[0]);
        }

        @Override
        public String toString() {
            StringBuilder result = new StringBuilder("Polyline: ");

            for (int i = 0; i < count; i++) {
                result.append(vertices[i]);

                if (i < count - 1) {
                    result.append(" -> ");
                }
            }

            result.append("\nTotal length: ").append(getTotalLength());
            result.append("\nClosed perimeter: ")
                    .append(getClosedPerimeter());

            return result.toString();
        }
    }

    public static void main(String[] args) {


        Polyline polyline = new Polyline(5);

        polyline.addVertex(0, 0);
        polyline.addVertex(3, 0);
        polyline.addVertex(3, 4);
        polyline.addVertex(0, 4);
        polyline.addVertex(0, 0);

        System.out.println("\nPolyline information:");
        System.out.println(polyline);

        System.out.println("\nTotal length: "
                + polyline.getTotalLength());

        System.out.println("Closed perimeter: "
                + polyline.getClosedPerimeter());


    }
}

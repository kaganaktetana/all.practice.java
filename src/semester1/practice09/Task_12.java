package semester1.practice09;

public class Task_12 {

    public static class Point2D {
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

    public static class LineSegment {
        private final Point2D start;
        private final Point2D end;

        public LineSegment(Point2D start, Point2D end) {
            if (start == null || end == null) {
                throw new IllegalArgumentException(
                        "Points cannot be null"
                );
            }

            this.start = new Point2D(
                    start.getX(), start.getY()
            );

            this.end = new Point2D(
                    end.getX(), end.getY()
            );
        }

        public double getLength() {
            return start.distanceTo(end);
        }

        public Point2D getMidpoint() {
            return new Point2D(
                    (start.getX() + end.getX()) / 2,
                    (start.getY() + end.getY()) / 2
            );
        }

        @Override
        public String toString() {
            return "LineSegment: start = " + start +
                    ", end = " + end +
                    ", length = " + getLength() +
                    ", midpoint = " + getMidpoint();
        }
    }

    // =============== MAIN METHOD ===============

    public static void main(String[] args) {

        Point2D point1 = new Point2D(2, 3);
        Point2D point2 = new Point2D(6, 7);

        LineSegment segment = new LineSegment(point1, point2);

        System.out.println("===== TASK 12 =====");

        System.out.println("First point: " + point1);
        System.out.println("Second point: " + point2);

        System.out.println("Length: " + segment.getLength());

        System.out.println("Midpoint: " + segment.getMidpoint());

        System.out.println("\nFull information:");
        System.out.println(segment);
    }
}

package semester1.practice13;

import java.util.HashMap;
import java.util.Objects;

public class Task_20 {

    static class Point2D {

        private final int x;
        private final int y;

        public Point2D(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public boolean equals(Object obj) {

            if (this == obj) {
                return true;
            }

            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }

            Point2D point = (Point2D) obj;

            return x == point.x && y == point.y;
        }

        @Override
        public int hashCode() {
            return Objects.hash(x, y);
        }

        @Override
        public String toString() {
            return "(" + x + ", " + y + ")";
        }
    }

    public static void main(String[] args) {

        HashMap<Point2D, String> mapCells = new HashMap<>();

        mapCells.put(new Point2D(1, 1), "Ліс");
        mapCells.put(new Point2D(2, 2), "Річка");
        mapCells.put(new Point2D(2, 3), "Місто");
        mapCells.put(new Point2D(4, 5), "Ліс");

        System.out.println("Карта місцевості:");

        for (HashMap.Entry<Point2D, String> entry
                : mapCells.entrySet()) {

            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        System.out.println("\nПошук клітинки (2, 3): "
                + mapCells.get(new Point2D(2, 3)));
    }
}

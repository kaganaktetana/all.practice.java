package semester1.practice13;

import java.util.HashMap;
import java.util.Map;

public class Task_27 {

    static class Vector2D {

        private double x;
        private double y;

        public Vector2D(double x, double y) {
            this.x = x;
            this.y = y;
        }

        public double length() {
            return Math.sqrt(x * x + y * y);
        }

        @Override
        public String toString() {
            return "(" + x + ", " + y + ")";
        }
    }

    public static void main(String[] args) {

        HashMap<String, Vector2D> vectors = new HashMap<>();

        vectors.put("v1", new Vector2D(3, 4));
        vectors.put("v2", new Vector2D(5, 12));
        vectors.put("v3", new Vector2D(1, 2));
        vectors.put("v4", new Vector2D(8, 15));
        vectors.put("v5", new Vector2D(6, 8));

        HashMap<String, Double> lengths = new HashMap<>();

        String maxVector = "";
        double maxLength = 0;

        for (Map.Entry<String, Vector2D> entry
                : vectors.entrySet()) {

            double currentLength = entry.getValue().length();

            lengths.put(entry.getKey(), currentLength);

            if (currentLength > maxLength) {
                maxLength = currentLength;
                maxVector = entry.getKey();
            }
        }

        System.out.println("Довжини векторів: " + lengths);

        System.out.println("Найдовший вектор: " + maxVector);
        System.out.println("Його довжина: " + maxLength);
    }
}

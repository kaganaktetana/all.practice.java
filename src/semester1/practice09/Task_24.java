package semester1.practice09;

public class Task_24 {

    public static class LinearEquation {
        private final double a;
        private final double b;
        private final double c;

        public LinearEquation(double a, double b, double c) {
            this.a = a;
            this.b = b;
            this.c = c;
        }

        public boolean isSatisfiedBy(double x, double y) {
            double result = a * x + b * y;
            return Math.abs(result - c) < 1e-6;
        }

        @Override
        public String toString() {
            return a + "x + " + b + "y = " + c;
        }
    }

    public static class EquationSystem {
        private final LinearEquation[] equations;
        private int count;

        public EquationSystem(int capacity) {
            equations = new LinearEquation[Math.max(0, capacity)];
            count = 0;
        }

        public boolean addEquation(LinearEquation equation) {
            if (equation == null || count >= equations.length) {
                return false;
            }

            equations[count++] = equation;
            return true;
        }

        public boolean checkSolution(double x, double y) {
            for (int i = 0; i < count; i++) {
                if (!equations[i].isSatisfiedBy(x, y)) {
                    return false;
                }
            }

            return true;
        }

        @Override
        public String toString() {
            StringBuilder result =
                    new StringBuilder("Equation system:\n");

            for (int i = 0; i < count; i++) {
                result.append(equations[i]).append("\n");
            }

            return result.toString();
        }
    }

    public static void main(String[] args) {
        EquationSystem system = new EquationSystem(3);

        system.addEquation(new LinearEquation(1, 1, 5));
        system.addEquation(new LinearEquation(2, -1, 1));

        System.out.println(system);

        System.out.println("(2, 3): " +
                system.checkSolution(2, 3));

        System.out.println("(1, 4): " +
                system.checkSolution(1, 4));
    }
}

package semester1.practice09;

public class Task_28 {

    public static abstract class AbstractSequence {
        private final String title;

        public AbstractSequence(String title) {
            this.title = title;
        }

        public abstract double getTerm(int index);

        public double sumFirstN(int n) {
            if (n < 0) {
                throw new IllegalArgumentException(
                        "N cannot be negative"
                );
            }

            double sum = 0;

            for (int i = 1; i <= n; i++) {
                sum += getTerm(i);
            }

            return sum;
        }

        @Override
        public String toString() {
            return "Sequence: " + title;
        }
    }

    public static class HarmonicSequence extends AbstractSequence {

        public HarmonicSequence() {
            super("Harmonic Sequence");
        }

        @Override
        public double getTerm(int index) {
            if (index < 1) {
                throw new IllegalArgumentException(
                        "Index must be at least 1"
                );
            }

            return 1.0 / index;
        }
    }

    public static class SquareNumbersSequence extends AbstractSequence {

        public SquareNumbersSequence() {
            super("Square Numbers Sequence");
        }

        @Override
        public double getTerm(int index) {
            if (index < 1) {
                throw new IllegalArgumentException(
                        "Index must be at least 1"
                );
            }

            return (double) index * index;
        }
    }

    public static void main(String[] args) {

        HarmonicSequence harmonic = new HarmonicSequence();

        SquareNumbersSequence squares =
                new SquareNumbersSequence();

        int n = 5;

        System.out.println("===== HARMONIC SEQUENCE =====");
        System.out.println(harmonic);
        System.out.println("First " + n + " terms:");

        for (int i = 1; i <= n; i++) {
            System.out.println(harmonic.getTerm(i));
        }

        System.out.println("Sum: " + harmonic.sumFirstN(n));

        System.out.println();

        System.out.println("===== SQUARE NUMBERS SEQUENCE =====");
        System.out.println(squares);
        System.out.println("First " + n + " terms:");

        for (int i = 1; i <= n; i++) {
            System.out.println(squares.getTerm(i));
        }

        System.out.println("Sum: " + squares.sumFirstN(n));
    }
}

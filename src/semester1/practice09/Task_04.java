package semester1.practice09;

public class Task_04 {

    static class ClosedInterval {
        private double start;
        private double end;

        public ClosedInterval(double start, double end) {
            resize(start, end);
        }

        public void resize(double newStart, double newEnd) {
            if (newStart > newEnd) {
                double temp = newStart;
                newStart = newEnd;
                newEnd = temp;
            }

            start = newStart;
            end = newEnd;
        }

        public double getLength() {
            return end - start;
        }

        public double getMidpoint() {
            return (start + end) / 2.0;
        }

        public boolean overlaps(ClosedInterval other) {
            if (other == null) {
                return false;
            }

            return start <= other.end && end >= other.start;
        }

        @Override
        public String toString() {
            return String.format(
                    "[%.2f; %.2f] (центр: %.2f, довжина: %.2f)",
                    start,
                    end,
                    getMidpoint(),
                    getLength()
            );
        }
    }

    public static void main(String[] args) {

        System.out.println("========== TASK 04 ==========");

        ClosedInterval interval1 =
                new ClosedInterval(2, 10);

        ClosedInterval interval2 =
                new ClosedInterval(7, 15);

        ClosedInterval interval3 =
                new ClosedInterval(20, 30);

        System.out.println("Перший інтервал: " + interval1);
        System.out.println("Другий інтервал: " + interval2);
        System.out.println("Третій інтервал: " + interval3);

        System.out.println("\nДовжина першого інтервалу: "
                + interval1.getLength());

        System.out.println("Середина першого інтервалу: "
                + interval1.getMidpoint());

        System.out.println("\nПеревірка перетину:");

        System.out.println("Інтервал 1 і 2: "
                + interval1.overlaps(interval2));

        System.out.println("Інтервал 1 і 3: "
                + interval1.overlaps(interval3));

        System.out.println("\nЗміна першого інтервалу:");

        interval1.resize(15, 5);

        System.out.println("Після resize(15, 5): " + interval1);
    }
}

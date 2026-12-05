package semester1.practice09;

public class Task_35 {

    public static class LandPlot {
        private final double totalPlotAreaM2;
        private final Task_25.AbstractShape[] structures;
        private int count;

        public LandPlot(double totalPlotAreaM2, int maxStructures) {
            this.totalPlotAreaM2 = Math.max(0, totalPlotAreaM2);
            this.structures =
                    new Task_25.AbstractShape[
                            Math.max(0, maxStructures)
                            ];
            this.count = 0;
        }

        public double getBuiltArea() {
            double total = 0;

            for (int i = 0; i < count; i++) {
                total += structures[i].getArea();
            }

            return total;
        }

        public boolean addStructure(Task_25.AbstractShape s) {
            if (s == null || count >= structures.length) {
                return false;
            }

            double newBuiltArea = getBuiltArea() + s.getArea();

            if (newBuiltArea > totalPlotAreaM2 * 0.6) {
                return false;
            }

            structures[count++] = s;
            return true;
        }

        public double getFreeGreenArea() {
            return totalPlotAreaM2 - getBuiltArea();
        }

        public void printInfo() {
            System.out.println("===== LAND PLOT =====");
            System.out.println("Total plot area: " +
                    totalPlotAreaM2 + " m²");

            System.out.println("Structures:");

            for (int i = 0; i < count; i++) {
                System.out.println(structures[i]);
            }

            System.out.println("---------------------");
            System.out.println("Built area: " +
                    getBuiltArea() + " m²");
            System.out.println("Free green area: " +
                    getFreeGreenArea() + " m²");
        }
    }

    public static void main(String[] args) {

        LandPlot plot = new LandPlot(500, 5);

        Task_25.CircleShape garden =
                new Task_25.CircleShape("Green", 5);

        Task_25.RectangleShape house =
                new Task_25.RectangleShape("Gray", 10, 15);

        Task_25.RectangleShape garage =
                new Task_25.RectangleShape("Brown", 8, 6);

        System.out.println("Add garden: " +
                plot.addStructure(garden));

        System.out.println("Add house: " +
                plot.addStructure(house));

        System.out.println("Add garage: " +
                plot.addStructure(garage));

        plot.printInfo();
    }
}

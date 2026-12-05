package semester1.practice09;

public class Task_33 {

    public static abstract class AbstractPcPart {
        private final String model;
        private final double priceUah;

        public AbstractPcPart(String model, double priceUah) {
            this.model = model;
            this.priceUah = Math.max(0, priceUah);
        }

        public abstract int getPowerConsumptionWatts();

        @Override
        public String toString() {
            return model + ", Price: " + priceUah +
                    " UAH, Power: " +
                    getPowerConsumptionWatts() + " W";
        }
    }

    public static class ProcessorPart extends AbstractPcPart {
        private int cores;
        private int watts;

        public ProcessorPart(String model, double priceUah,
                             int cores, int watts) {
            super(model, priceUah);
            this.cores = cores;
            this.watts = Math.max(0, watts);
        }

        @Override
        public int getPowerConsumptionWatts() {
            return watts;
        }
    }

    public static class VideoCardPart extends AbstractPcPart {
        private int vramGb;
        private int watts;

        public VideoCardPart(String model, double priceUah,
                             int vramGb, int watts) {
            super(model, priceUah);
            this.vramGb = vramGb;
            this.watts = Math.max(0, watts);
        }

        @Override
        public int getPowerConsumptionWatts() {
            return watts;
        }
    }

    public static class DesktopPC {
        private final int psuMaxWatts;
        private final AbstractPcPart[] parts;
        private int count;

        public DesktopPC(int psuMaxWatts, int maxParts) {
            this.psuMaxWatts = Math.max(0, psuMaxWatts);
            this.parts = new AbstractPcPart[Math.max(0, maxParts)];
            this.count = 0;
        }

        public boolean addPart(AbstractPcPart part) {
            if (part == null || count >= parts.length) {
                return false;
            }

            parts[count++] = part;
            return true;
        }

        public int getTotalPowerConsumption() {
            int total = 0;

            for (int i = 0; i < count; i++) {
                total += parts[i].getPowerConsumptionWatts();
            }

            return total;
        }

        public boolean isSystemStable() {
            return getTotalPowerConsumption() <= psuMaxWatts * 0.8;
        }

        public void printConfiguration() {
            System.out.println("===== PC CONFIGURATION =====");

            for (int i = 0; i < count; i++) {
                System.out.println(parts[i]);
            }

            System.out.println("----------------------------");
            System.out.println("Total power: " +
                    getTotalPowerConsumption() + " W");
            System.out.println("PSU capacity: " +
                    psuMaxWatts + " W");
            System.out.println("System stable: " +
                    isSystemStable());
        }
    }

    public static void main(String[] args) {

        DesktopPC pc = new DesktopPC(750, 5);

        ProcessorPart processor = new ProcessorPart(
                "Intel Core i7", 12000, 8, 125
        );

        VideoCardPart videoCard = new VideoCardPart(
                "NVIDIA RTX 4070", 25000, 12, 220
        );

        pc.addPart(processor);
        pc.addPart(videoCard);

        pc.printConfiguration();
    }
}

package semester1.practice09;

public class Task_26 {

    public static abstract class AbstractPowerPlant {
        private final String stationName;
        protected double baseCapacityMw;

        public AbstractPowerPlant(String stationName,
                                  double baseCapacityMw) {
            this.stationName = stationName;
            this.baseCapacityMw = Math.max(0, baseCapacityMw);
        }

        public abstract double generateMegawatts();

        public double calculateDailyProfit(double tariffPerMwh) {
            return generateMegawatts() * 24 *
                    Math.max(0, tariffPerMwh);
        }

        @Override
        public String toString() {
            return "Station: " + stationName +
                    ", Capacity: " + baseCapacityMw +
                    " MW, Generated: " +
                    generateMegawatts() + " MW";
        }
    }

    public static class SolarPowerPlant extends AbstractPowerPlant {
        private double sunIntensityFactor;

        public SolarPowerPlant(String stationName,
                               double baseCapacityMw,
                               double sunIntensityFactor) {
            super(stationName, baseCapacityMw);
            this.sunIntensityFactor = Math.max(0,
                    Math.min(1, sunIntensityFactor));
        }

        @Override
        public double generateMegawatts() {
            return baseCapacityMw * sunIntensityFactor;
        }
    }

    public static class WindPowerPlant extends AbstractPowerPlant {
        private double windSpeedMs;

        public WindPowerPlant(String stationName,
                              double baseCapacityMw,
                              double windSpeedMs) {
            super(stationName, baseCapacityMw);
            this.windSpeedMs = windSpeedMs;
        }

        @Override
        public double generateMegawatts() {
            if (windSpeedMs < 3 || windSpeedMs > 25) {
                return 0;
            }

            return baseCapacityMw;
        }
    }

    public static void main(String[] args) {

        SolarPowerPlant solar = new SolarPowerPlant(
                "Solar Station", 100, 0.8
        );

        WindPowerPlant wind = new WindPowerPlant(
                "Wind Station", 150, 12
        );

        System.out.println("===== SOLAR POWER PLANT =====");
        System.out.println(solar);
        System.out.println("Daily profit: " +
                solar.calculateDailyProfit(5) + " UAH");

        System.out.println();

        System.out.println("===== WIND POWER PLANT =====");
        System.out.println(wind);
        System.out.println("Daily profit: " +
                wind.calculateDailyProfit(5) + " UAH");
    }
}

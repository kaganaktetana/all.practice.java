package semester1.practice09;

public class Task_31 {

    public static abstract class AbstractSensor {
        private final String location;
        private final double minSafe;
        private final double maxSafe;

        public AbstractSensor(String location,
                              double minSafe,
                              double maxSafe) {
            this.location = location;
            this.minSafe = minSafe;
            this.maxSafe = maxSafe;
        }

        public abstract double readValue();

        public abstract String getUnit();

        public final boolean isAlarmTriggered() {
            double value = readValue();
            return value < minSafe || value > maxSafe;
        }

        @Override
        public String toString() {
            return "Location: " + location +
                    ", Value: " + readValue() + " " + getUnit() +
                    ", Alarm: " + isAlarmTriggered();
        }
    }

    public static class PressureSensor extends AbstractSensor {
        private double rawPressureBar;
        private double calibrationFactor;

        public PressureSensor(String location,
                              double minSafe,
                              double maxSafe,
                              double rawPressureBar,
                              double calibrationFactor) {
            super(location, minSafe, maxSafe);
            this.rawPressureBar = rawPressureBar;
            this.calibrationFactor = calibrationFactor;
        }

        @Override
        public double readValue() {
            return rawPressureBar * calibrationFactor;
        }

        @Override
        public String getUnit() {
            return "bar";
        }
    }

    public static class RadiationSensor extends AbstractSensor {
        private double radiationLevel;

        public RadiationSensor(String location,
                               double minSafe,
                               double maxSafe,
                               double radiationLevel) {
            super(location, minSafe, maxSafe);
            this.radiationLevel = radiationLevel;
        }

        @Override
        public double readValue() {
            return radiationLevel;
        }

        @Override
        public String getUnit() {
            return "µSv/h";
        }
    }

    public static void main(String[] args) {

        PressureSensor pressure = new PressureSensor(
                "Boiler room", 1.0, 5.0, 4.5, 1.1
        );

        RadiationSensor radiation = new RadiationSensor(
                "Laboratory", 0.0, 0.3, 0.5
        );

        System.out.println("===== SENSOR REPORT =====");

        System.out.println(pressure);

        System.out.println(radiation);
    }
}

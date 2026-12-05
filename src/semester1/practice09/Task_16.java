
package semester1.practice09;

public class Task_16 {

    public static class TemperatureSensor {
        private double currentTemp;

        public TemperatureSensor(double currentTemp) {
            this.currentTemp = currentTemp;
        }

        public double getCurrentTemp() {
            return currentTemp;
        }

        public void setCurrentTemp(double currentTemp) {
            this.currentTemp = currentTemp;
        }

        @Override
        public String toString() {
            return "Current temperature: " + currentTemp + " C";
        }
    }

    public static class HeatingUnit {
        private boolean heatingOn;
        private double powerKw;

        public HeatingUnit(double powerKw) {
            this.powerKw = Math.max(0, powerKw);
            this.heatingOn = false;
        }

        public void turnOn() {
            heatingOn = true;
        }

        public void turnOff() {
            heatingOn = false;
        }

        public boolean isHeatingOn() {
            return heatingOn;
        }

        @Override
        public String toString() {
            return "Heating: " + (heatingOn ? "ON" : "OFF") +
                    ", Power: " + powerKw + " kW";
        }
    }

    public static class ClimateController {
        private final TemperatureSensor sensor;
        private final HeatingUnit heatingUnit;
        private double targetTemp;

        public ClimateController(TemperatureSensor sensor,
                                 HeatingUnit heatingUnit,
                                 double targetTemp) {
            this.sensor = sensor;
            this.heatingUnit = heatingUnit;
            this.targetTemp = targetTemp;
        }

        public void regulate() {
            double currentTemp = sensor.getCurrentTemp();

            if (currentTemp < targetTemp - 0.5) {
                heatingUnit.turnOn();
            } else if (currentTemp >= targetTemp) {
                heatingUnit.turnOff();
            }
        }

        @Override
        public String toString() {
            return "===== CLIMATE CONTROL REPORT =====\n" +
                    sensor + "\n" +
                    "Target temperature: " + targetTemp + " C\n" +
                    heatingUnit + "\n" +
                    "==================================";
        }
    }

    public static void main(String[] args) {

        System.out.println("===== TASK 16 =====");

        TemperatureSensor sensor =
                new TemperatureSensor(18.0);

        HeatingUnit heatingUnit =
                new HeatingUnit(2.5);

        ClimateController controller =
                new ClimateController(sensor, heatingUnit, 22.0);

        System.out.println("\nInitial state:");
        controller.regulate();
        System.out.println(controller);

        System.out.println("\nTemperature increased to 21.0 C:");
        sensor.setCurrentTemp(21.0);
        controller.regulate();
        System.out.println(controller);

        System.out.println("\nTemperature reached 22.0 C:");
        sensor.setCurrentTemp(22.0);
        controller.regulate();
        System.out.println(controller);

        System.out.println("\nTemperature decreased to 19.0 C:");
        sensor.setCurrentTemp(19.0);
        controller.regulate();
        System.out.println(controller);

        System.out.println("\n===== END OF TASK 16 =====");
    }
}

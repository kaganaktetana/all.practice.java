package semester1.practice09;

public class Task_38 {

    public static class EmergencySiren {
        private boolean sounding;

        public EmergencySiren() {
            this.sounding = false;
        }

        public void activate() {
            sounding = true;
            System.out.println("!!! EMERGENCY SIREN ACTIVATED !!!");
        }

        public boolean isSounding() {
            return sounding;
        }
    }

    public static class SmartLab {
        private final EmergencySiren siren;
        private final Task_31.AbstractSensor[] sensors;

        public SmartLab(int maxSensors) {
            this.siren = new EmergencySiren();
            this.sensors =
                    new Task_31.AbstractSensor[
                            Math.max(0, maxSensors)
                            ];
        }

        public boolean addSensor(Task_31.AbstractSensor sensor) {
            if (sensor == null) {
                return false;
            }

            for (int i = 0; i < sensors.length; i++) {
                if (sensors[i] == null) {
                    sensors[i] = sensor;
                    return true;
                }
            }

            return false;
        }

        public void runDiagnostics() {
            boolean alarmDetected = false;

            System.out.println("===== SMART LAB DIAGNOSTICS =====");

            for (Task_31.AbstractSensor sensor : sensors) {
                if (sensor != null) {
                    System.out.println(sensor);

                    if (sensor.isAlarmTriggered()) {
                        alarmDetected = true;
                    }
                }
            }

            if (alarmDetected) {
                siren.activate();
            } else {
                System.out.println(
                        "All sensors are within safe limits."
                );
            }

            System.out.println("Siren sounding: " +
                    siren.isSounding());

            System.out.println("=================================");
        }
    }

    public static void main(String[] args) {

        SmartLab lab = new SmartLab(3);

        Task_31.PressureSensor pressure =
                new Task_31.PressureSensor(
                        "Main laboratory",
                        1.0,
                        5.0,
                        3.5,
                        1.0
                );

        Task_31.RadiationSensor radiation =
                new Task_31.RadiationSensor(
                        "Reactor room",
                        0,
                        10,
                        15
                );

        Task_31.PressureSensor pressure2 =
                new Task_31.PressureSensor(
                        "Storage room",
                        1.0,
                        5.0,
                        2.5,
                        1.0
                );

        lab.addSensor(pressure);
        lab.addSensor(radiation);
        lab.addSensor(pressure2);

        lab.runDiagnostics();
    }
}

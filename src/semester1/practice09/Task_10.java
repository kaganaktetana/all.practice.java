package semester1.practice09;

public class Task_10 {

    public static class Engine {
        private final String fuelType;
        private final int volumeCc;
        private int rpm;
        private boolean started;

        public Engine(String fuelType, int volumeCc) {
            this.fuelType = fuelType;
            this.volumeCc = volumeCc;
            this.rpm = 0;
            this.started = false;
        }

        public void start() {
            started = true;
            rpm = 800;
        }

        public void stop() {
            started = false;
            rpm = 0;
        }

        public void setRpm(int rpm) {
            if (started && rpm >= 0) {
                this.rpm = rpm;
            }
        }

        public boolean isStarted() {
            return started;
        }

        public int getRpm() {
            return rpm;
        }

        @Override
        public String toString() {
            return "Engine: fuel = " + fuelType +
                    ", volume = " + volumeCc + " cc" +
                    ", RPM = " + rpm +
                    ", started = " + started;
        }
    }

    public static class Automobile {
        private final String model;
        private double speed;
        private final Engine engine;

        public Automobile(String model, Engine engine) {
            this.model = model;
            this.engine = engine;
            this.speed = 0;
        }

        public void accelerate(double deltaSpeed) {
            if (engine.isStarted() && deltaSpeed > 0) {
                speed += deltaSpeed;

                engine.setRpm(
                        engine.getRpm() + (int) (deltaSpeed * 100)
                );

                System.out.println("Car accelerated!");
            } else {
                System.out.println(
                        "Cannot accelerate! Engine is off or speed is invalid."
                );
            }
        }

        @Override
        public String toString() {
            return "Automobile: " + model +
                    ", speed = " + speed + " km/h\n" +
                    engine;
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {

        Engine engine = new Engine("Petrol", 2000);

        Automobile car = new Automobile("BMW M5", engine);

        System.out.println("=== AUTOMOBILE TEST ===");

        System.out.println("\nInitial state:");
        System.out.println(car);

        System.out.println("\nTrying to accelerate with engine OFF:");
        car.accelerate(30);

        System.out.println("\nStarting engine...");
        engine.start();

        System.out.println(engine);

        System.out.println("\nAccelerating by 50 km/h:");
        car.accelerate(50);

        System.out.println("\nAccelerating by 30 km/h:");
        car.accelerate(30);

        System.out.println("\nFinal automobile state:");
        System.out.println(car);

        System.out.println("\nStopping engine...");
        engine.stop();

        System.out.println(car);
    }
}

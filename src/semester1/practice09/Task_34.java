package semester1.practice09;

public class Task_34 {

    public static abstract class AbstractThruster {
        private final String thrusterId;

        public AbstractThruster(String thrusterId) {
            this.thrusterId = thrusterId;
        }

        public abstract double getThrustKn();

        public abstract double getFuelBurnRate();

        @Override
        public String toString() {
            return "Thruster: " + thrusterId +
                    ", Thrust: " + getThrustKn() +
                    " kN, Fuel rate: " + getFuelBurnRate();
        }
    }

    public static class ChemicalThruster extends AbstractThruster {
        private double thrustKn;
        private double fuelBurnRate;

        public ChemicalThruster(String id, double thrustKn,
                                double fuelBurnRate) {
            super(id);
            this.thrustKn = Math.max(0, thrustKn);
            this.fuelBurnRate = Math.max(0, fuelBurnRate);
        }

        @Override
        public double getThrustKn() {
            return thrustKn;
        }

        @Override
        public double getFuelBurnRate() {
            return fuelBurnRate;
        }
    }

    public static class IonThruster extends AbstractThruster {
        private double thrustKn;
        private double fuelBurnRate;

        public IonThruster(String id, double thrustKn,
                           double fuelBurnRate) {
            super(id);
            this.thrustKn = Math.max(0, thrustKn);
            this.fuelBurnRate = Math.max(0, fuelBurnRate);
        }

        @Override
        public double getThrustKn() {
            return thrustKn;
        }

        @Override
        public double getFuelBurnRate() {
            return fuelBurnRate;
        }
    }

    public static class Spacecraft {
        private final String shipName;
        private final double dryMassTons;
        private final AbstractThruster[] thrusters;
        private int count;

        public Spacecraft(String shipName,
                          double dryMassTons,
                          int maxThrusters) {
            this.shipName = shipName;
            this.dryMassTons = Math.max(0, dryMassTons);
            this.thrusters =
                    new AbstractThruster[Math.max(0, maxThrusters)];
            this.count = 0;
        }

        public boolean addThruster(AbstractThruster thruster) {
            if (thruster == null || count >= thrusters.length) {
                return false;
            }

            thrusters[count++] = thruster;
            return true;
        }

        public double getTotalThrustKn() {
            double total = 0;

            for (int i = 0; i < count; i++) {
                total += thrusters[i].getThrustKn();
            }

            return total;
        }

        public double getInitialAcceleration() {
            if (dryMassTons <= 0) {
                return 0;
            }

            return getTotalThrustKn() / dryMassTons;
        }

        public void printInfo() {
            System.out.println("===== SPACECRAFT INFO =====");
            System.out.println("Spacecraft: " + shipName);

            for (int i = 0; i < count; i++) {
                System.out.println(thrusters[i]);
            }

            System.out.println("---------------------------");
            System.out.println("Total thrust: " +
                    getTotalThrustKn() + " kN");
            System.out.println("Initial acceleration: " +
                    getInitialAcceleration() + " m/s²");
        }
    }

    public static void main(String[] args) {

        Spacecraft ship = new Spacecraft(
                "Voyager", 100, 4
        );

        ChemicalThruster chemical = new ChemicalThruster(
                "Chemical-01", 500, 20
        );

        IonThruster ion = new IonThruster(
                "Ion-01", 100, 2
        );

        ship.addThruster(chemical);
        ship.addThruster(ion);

        ship.printInfo();
    }
}

package semester1.practice09;

public class Task_30 {

    public static abstract class Solid3D {
        private final String materialName;
        private final double densityKgPerM3;

        public Solid3D(String materialName,
                       double densityKgPerM3) {
            this.materialName = materialName;
            this.densityKgPerM3 = Math.max(0, densityKgPerM3);
        }

        public abstract double getVolume();

        public abstract double getSurfaceArea();

        public final double getMassKg() {
            return densityKgPerM3 * getVolume();
        }

        @Override
        public String toString() {
            return "Material: " + materialName +
                    ", Volume: " + getVolume() + " m3" +
                    ", Surface area: " + getSurfaceArea() + " m2" +
                    ", Mass: " + getMassKg() + " kg";
        }
    }

    public static class Sphere3D extends Solid3D {
        private double radius;

        public Sphere3D(String materialName,
                        double densityKgPerM3,
                        double radius) {
            super(materialName, densityKgPerM3);
            this.radius = Math.max(0, radius);
        }

        @Override
        public double getVolume() {
            return (4.0 / 3.0) * Math.PI *
                    Math.pow(radius, 3);
        }

        @Override
        public double getSurfaceArea() {
            return 4 * Math.PI * radius * radius;
        }
    }

    public static class Cylinder3D extends Solid3D {
        private double radius;
        private double height;

        public Cylinder3D(String materialName,
                          double densityKgPerM3,
                          double radius,
                          double height) {
            super(materialName, densityKgPerM3);
            this.radius = Math.max(0, radius);
            this.height = Math.max(0, height);
        }

        @Override
        public double getVolume() {
            return Math.PI * radius * radius * height;
        }

        @Override
        public double getSurfaceArea() {
            return 2 * Math.PI * radius *
                    (radius + height);
        }
    }

    public static void main(String[] args) {

        Sphere3D sphere = new Sphere3D(
                "Gold", 19300, 2
        );

        Cylinder3D cylinder = new Cylinder3D(
                "Steel", 7850, 1, 3
        );

        System.out.println("===== SPHERE =====");
        System.out.println(sphere);

        System.out.println("\n===== CYLINDER =====");
        System.out.println(cylinder);
    }
}

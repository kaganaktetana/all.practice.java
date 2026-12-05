package semester1.practice09;

public class Task_01 {
    private final double latitude;
    private final double longitude;

    public Task_01(double latitude, double longitude) {
        this.latitude = Math.max(-90.0, Math.min(90.0, latitude));
        this.longitude = Math.max(-180.0, Math.min(180.0, longitude));
    }

    public Task_01 shift(double dLat, double dLon) {
        return new Task_01(latitude + dLat, longitude + dLon);
    }

    @Override
    public String toString() {
        return "Latitude: " + latitude +
                ", Longitude: " + longitude;
    }

    public static void main(String[] args) {
        Task_01 point = new Task_01(50.45, 30.52);

        System.out.println("Початкові координати:");
        System.out.println(point);

        Task_01 shiftedPoint = point.shift(5.0, 10.0);

        System.out.println("\nНові координати:");
        System.out.println(shiftedPoint);

        System.out.println("\nПеревірка обмежень:");
        Task_01 limitedPoint = new Task_01(120.0, 200.0);
        System.out.println(limitedPoint);
    }
}

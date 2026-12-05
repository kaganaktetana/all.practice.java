
package semester1.practice09;

public class Task_23 {

    public static class TrainCarriage {
        private final int carriageNumber;
        private final String type;
        private final int totalSeats;
        private int occupiedSeats;

        public TrainCarriage(int carriageNumber, String type,
                             int totalSeats, int occupiedSeats) {
            this.carriageNumber = carriageNumber;
            this.type = type;
            this.totalSeats = Math.max(0, totalSeats);
            this.occupiedSeats = Math.max(0,
                    Math.min(totalSeats, occupiedSeats));
        }

        public int getCarriageNumber() {
            return carriageNumber;
        }

        public int getFreeSeats() {
            return totalSeats - occupiedSeats;
        }

        public boolean bookSeats(int seatsToBook) {
            if (seatsToBook <= 0 ||
                    getFreeSeats() < seatsToBook) {
                return false;
            }

            occupiedSeats += seatsToBook;
            return true;
        }

        @Override
        public String toString() {
            return "Carriage №" + carriageNumber +
                    ", type: " + type +
                    ", occupied: " + occupiedSeats +
                    "/" + totalSeats +
                    ", free: " + getFreeSeats();
        }
    }

    public static class PassengerTrain {
        private final String route;
        private final TrainCarriage[] carriages;
        private int carriageCount;

        public PassengerTrain(String route, int capacity) {
            this.route = route;
            this.carriages = new TrainCarriage[Math.max(0, capacity)];
            this.carriageCount = 0;
        }

        public boolean attachCarriage(TrainCarriage c) {
            if (c == null || carriageCount >= carriages.length) {
                return false;
            }

            for (int i = 0; i < carriageCount; i++) {
                if (carriages[i].getCarriageNumber()
                        == c.getCarriageNumber()) {
                    return false;
                }
            }

            carriages[carriageCount++] = c;
            return true;
        }

        public int getTotalFreeSeats() {
            int total = 0;

            for (int i = 0; i < carriageCount; i++) {
                total += carriages[i].getFreeSeats();
            }

            return total;
        }

        public boolean bookTicketsInCarriage(
                int carriageNumber, int seatsToBook) {

            for (int i = 0; i < carriageCount; i++) {
                if (carriages[i].getCarriageNumber()
                        == carriageNumber) {
                    return carriages[i].bookSeats(seatsToBook);
                }
            }

            return false;
        }

        @Override
        public String toString() {
            StringBuilder result = new StringBuilder(
                    "Train route: " + route + "\n"
            );

            for (int i = 0; i < carriageCount; i++) {
                result.append(carriages[i]).append("\n");
            }

            result.append("Total free seats: ")
                    .append(getTotalFreeSeats());

            return result.toString();
        }
    }

    public static void main(String[] args) {

        PassengerTrain train =
                new PassengerTrain("Lviv - Kyiv", 4);

        TrainCarriage carriage1 =
                new TrainCarriage(1, "Купе", 40, 10);

        TrainCarriage carriage2 =
                new TrainCarriage(2, "Плацкарт", 54, 20);

        TrainCarriage carriage3 =
                new TrainCarriage(3, "Інтерсіті", 30, 5);

        train.attachCarriage(carriage1);
        train.attachCarriage(carriage2);
        train.attachCarriage(carriage3);

        System.out.println("Initial train:");
        System.out.println(train);

        System.out.println("\nBooking 5 tickets in carriage 1:");

        boolean result1 =
                train.bookTicketsInCarriage(1, 5);

        System.out.println("Booking successful: " + result1);

        System.out.println("\nBooking 10 tickets in carriage 2:");

        boolean result2 =
                train.bookTicketsInCarriage(2, 10);

        System.out.println("Booking successful: " + result2);

        System.out.println("\nTrying to book 100 tickets in carriage 3:");

        boolean result3 =
                train.bookTicketsInCarriage(3, 100);

        System.out.println("Booking successful: " + result3);

        System.out.println("\nFinal train:");
        System.out.println(train);
    }
}

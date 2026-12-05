package semester1.practice09;

public class Task_27 {

    public static abstract class AbstractEmployee {
        private final int id;
        private final String name;
        protected double taxRate;

        public AbstractEmployee(int id, String name,
                                double taxRate) {
            this.id = id;
            this.name = name;
            this.taxRate = Math.max(0,
                    Math.min(1, taxRate));
        }

        public abstract double calculateGrossSalary();

        public final double calculateNetSalary() {
            return calculateGrossSalary() * (1.0 - taxRate);
        }

        @Override
        public String toString() {
            return "Employee ID: " + id +
                    ", Name: " + name +
                    ", Gross salary: " + calculateGrossSalary() +
                    ", Net salary: " + calculateNetSalary();
        }
    }

    public static class SalariedEmployee extends AbstractEmployee {
        private double monthlySalary;
        private double bonus;

        public SalariedEmployee(int id, String name,
                                double taxRate,
                                double monthlySalary,
                                double bonus) {
            super(id, name, taxRate);
            this.monthlySalary = Math.max(0, monthlySalary);
            this.bonus = Math.max(0, bonus);
        }

        @Override
        public double calculateGrossSalary() {
            return monthlySalary + bonus;
        }
    }

    public static class HourlyContractor extends AbstractEmployee {
        private int hoursWorked;
        private double hourlyRate;

        public HourlyContractor(int id, String name,
                                double taxRate,
                                int hoursWorked,
                                double hourlyRate) {
            super(id, name, taxRate);
            this.hoursWorked = Math.max(0, hoursWorked);
            this.hourlyRate = Math.max(0, hourlyRate);
        }

        @Override
        public double calculateGrossSalary() {
            int regularHours = Math.min(hoursWorked, 160);
            int overtimeHours = Math.max(0, hoursWorked - 160);

            return regularHours * hourlyRate +
                    overtimeHours * hourlyRate * 1.5;
        }
    }

    public static void main(String[] args) {

        SalariedEmployee employee1 = new SalariedEmployee(
                1, "Ivan", 0.195, 20000, 3000
        );

        HourlyContractor employee2 = new HourlyContractor(
                2, "Petro", 0.195, 180, 150
        );

        System.out.println("===== SALARIED EMPLOYEE =====");
        System.out.println(employee1);

        System.out.println();

        System.out.println("===== HOURLY CONTRACTOR =====");
        System.out.println(employee2);
    }
}

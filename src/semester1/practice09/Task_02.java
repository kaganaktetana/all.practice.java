
package semester1.practice09;

import java.util.Arrays;

public class Task_02 {

    static class LabMeasurement {
        private final String experimentName;
        private final double[] samples;

        public LabMeasurement(String experimentName, double[] samples) {
            this.experimentName = experimentName;

            if (samples == null) {
                this.samples = new double[0];
            } else {
                this.samples = Arrays.copyOf(samples, samples.length);
            }
        }

        public String getExperimentName() {
            return experimentName;
        }

        public double[] getSamples() {
            return Arrays.copyOf(samples, samples.length);
        }

        @Override
        public String toString() {
            return "LabMeasurement{" +
                    "experimentName='" + experimentName + '\'' +
                    ", samples=" + Arrays.toString(samples) +
                    '}';
        }
    }

    public static void main(String[] args) {

        System.out.println("========== TASK 02 ==========");

        double[] measurements = {12.5, 15.7, 18.2};

        LabMeasurement lab = new LabMeasurement(
                "Temperature Experiment",
                measurements
        );

        System.out.println("Початкові результати:");
        System.out.println(lab);

        // Змінюємо зовнішній масив
        measurements[0] = 999.0;

        System.out.println("\nПісля зміни зовнішнього масиву:");
        System.out.println(lab);

        // Отримуємо копію через getter
        double[] copiedSamples = lab.getSamples();

        // Змінюємо копію
        copiedSamples[1] = 999.0;

        System.out.println("\nПісля зміни масиву з геттера:");
        System.out.println(lab);

        System.out.println("\nВисновок:");
        System.out.println("Внутрішній масив залишився незмінним!");
    }
}

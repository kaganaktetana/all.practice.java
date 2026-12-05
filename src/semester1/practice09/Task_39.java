package semester1.practice09;

public class Task_39 {

    public static abstract class AbstractFilter {
        private final String filterName;

        public AbstractFilter(String filterName) {
            this.filterName = filterName;
        }

        public abstract double processSample(double x);

        @Override
        public String toString() {
            return filterName;
        }
    }

    public static class AmplifierFilter extends AbstractFilter {
        private double gain;

        public AmplifierFilter(double gain) {
            super("Amplifier Filter");
            this.gain = gain;
        }

        @Override
        public double processSample(double x) {
            return x * gain;
        }
    }

    public static class ClippingFilter extends AbstractFilter {
        private double threshold;

        public ClippingFilter(double threshold) {
            super("Clipping Filter");
            this.threshold = Math.abs(threshold);
        }

        @Override
        public double processSample(double x) {
            return Math.max(-threshold,
                    Math.min(threshold, x));
        }
    }

    public static class SignalProcessor {
        private final AbstractFilter[] pipeline;

        public SignalProcessor(AbstractFilter[] pipeline) {
            if (pipeline == null) {
                this.pipeline = new AbstractFilter[0];
            } else {
                this.pipeline = pipeline.clone();
            }
        }

        public double[] processSignal(double[] signal) {
            if (signal == null) {
                return new double[0];
            }

            double[] result = signal.clone();

            for (AbstractFilter filter : pipeline) {
                if (filter != null) {
                    for (int i = 0; i < result.length; i++) {
                        result[i] =
                                filter.processSample(result[i]);
                    }
                }
            }

            return result;
        }
    }

    public static void main(String[] args) {

        AbstractFilter[] filters = {
                new AmplifierFilter(2.0),
                new ClippingFilter(10.0)
        };

        SignalProcessor processor =
                new SignalProcessor(filters);

        double[] signal = {2.0, 4.0, 6.0, -8.0, 7.0};

        double[] result = processor.processSignal(signal);

        System.out.println("===== SIGNAL PROCESSOR =====");

        System.out.print("Original signal: ");

        for (double value : signal) {
            System.out.print(value + " ");
        }

        System.out.println();

        System.out.print("Processed signal: ");

        for (double value : result) {
            System.out.print(value + " ");
        }

        System.out.println();
        System.out.println("============================");
    }
}

package semester1.practice09;

import java.util.Arrays;

    public class Task_07 {

        static class EncapsulatedPolynomial {
            private final double[] coeffs;

            // Конструктор із захисним копіюванням
            public EncapsulatedPolynomial(double[] coeffs) {
                if (coeffs == null) {
                    this.coeffs = new double[0];
                } else {
                    this.coeffs = Arrays.copyOf(coeffs, coeffs.length);
                }
            }

            // Отримання степеня многочлена
            public int getDegree() {
                return coeffs.length - 1;
            }

            // Отримання коефіцієнта за степенем
            public double getCoefficient(int power) {
                if (power < 0 || power >= coeffs.length) {
                    System.out.println("Помилка: неправильний степінь!");
                    return 0.0;
                }

                return coeffs[power];
            }

            // Обчислення значення многочлена
            public double evaluate(double x) {
                double result = 0.0;

                // Схема Горнера
                for (int i = coeffs.length - 1; i >= 0; i--) {
                    result = result * x + coeffs[i];
                }

                return result;
            }

            // Формування математичного запису
            @Override
            public String toString() {
                if (coeffs.length == 0) {
                    return "P(x) = 0";
                }

                StringBuilder sb = new StringBuilder("P(x) = ");

                for (int i = coeffs.length - 1; i >= 0; i--) {

                    if (coeffs[i] == 0) {
                        continue;
                    }

                    if (sb.length() > 7 && coeffs[i] > 0) {
                        sb.append(" + ");
                    } else if (sb.length() > 7 && coeffs[i] < 0) {
                        sb.append(" - ");
                    } else if (coeffs[i] < 0) {
                        sb.append("-");
                    }

                    double value = Math.abs(coeffs[i]);

                    if (i == 0) {
                        sb.append(value);
                    } else {
                        if (value != 1) {
                            sb.append(value);
                        }

                        sb.append("x");

                        if (i > 1) {
                            sb.append("^").append(i);
                        }
                    }
                }

                return sb.toString();
            }
        }

        public static void main(String[] args) {

            System.out.println("========== TASK 07: POLYNOMIAL ==========");

            double[] coefficients = {2, -3, 4, 1};

            EncapsulatedPolynomial polynomial =
                    new EncapsulatedPolynomial(coefficients);

            System.out.println("\nМногочлен:");
            System.out.println(polynomial);

            System.out.println("\nСтепінь многочлена:");
            System.out.println(polynomial.getDegree());

            System.out.println("\nКоефіцієнт при x^2:");
            System.out.println(polynomial.getCoefficient(2));

            System.out.println("\nОбчислення P(2):");
            System.out.println(polynomial.evaluate(2));

            System.out.println("\nПеревірка неправильного індексу:");
            System.out.println(polynomial.getCoefficient(10));

            System.out.println("\nПеревірка захисного копіювання:");

            coefficients[0] = 100;

            System.out.println("Початковий масив змінено.");
            System.out.println("Многочлен залишився:");
            System.out.println(polynomial);

            System.out.println("=========================================");
        }
    }

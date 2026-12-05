package semester1.practice09;

public class Task_29 {

    public static abstract class AbstractTransaction {
        private final String txId;
        protected final double amount;

        public AbstractTransaction(String txId, double amount) {
            this.txId = txId;
            this.amount = Math.max(0, amount);
        }

        public abstract double calculateCommission();

        public final double getTotalDebit() {
            return amount + calculateCommission();
        }

        @Override
        public String toString() {
            return "Transaction ID: " + txId +
                    ", Amount: " + amount +
                    ", Commission: " + calculateCommission() +
                    ", Total debit: " + getTotalDebit();
        }
    }

    public static class DomesticTransfer extends AbstractTransaction {

        public DomesticTransfer(String txId, double amount) {
            super(txId, amount);
        }

        @Override
        public double calculateCommission() {
            return Math.max(5.0, amount * 0.005);
        }
    }

    public static class CryptoTransfer extends AbstractTransaction {
        private double networkGasFee;

        public CryptoTransfer(String txId, double amount,
                              double networkGasFee) {
            super(txId, amount);
            this.networkGasFee = Math.max(0, networkGasFee);
        }

        @Override
        public double calculateCommission() {
            return networkGasFee;
        }
    }

    public static void main(String[] args) {

        DomesticTransfer domestic = new DomesticTransfer(
                "TX001", 1000
        );

        CryptoTransfer crypto = new CryptoTransfer(
                "TX002", 2000, 25
        );

        System.out.println("===== DOMESTIC TRANSFER =====");
        System.out.println(domestic);

        System.out.println();

        System.out.println("===== CRYPTO TRANSFER =====");
        System.out.println(crypto);
    }
}

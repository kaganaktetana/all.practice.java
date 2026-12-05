package semester1.practice09;

public class Task_36 {

    public static abstract class AbstractAsset {
        private final String ticker;
        protected double investedAmount;

        public AbstractAsset(String ticker, double investedAmount) {
            this.ticker = ticker;
            this.investedAmount = Math.max(0, investedAmount);
        }

        public abstract double calculateAnnualReturn();

        public double getInvestedAmount() {
            return investedAmount;
        }

        @Override
        public String toString() {
            return ticker + ", Invested: " + investedAmount +
                    ", Annual return: " + calculateAnnualReturn();
        }
    }

    public static class GovernmentBond extends AbstractAsset {
        private double couponRate;

        public GovernmentBond(String ticker, double investedAmount,
                              double couponRate) {
            super(ticker, investedAmount);
            this.couponRate = Math.max(0, couponRate);
        }

        @Override
        public double calculateAnnualReturn() {
            return investedAmount * couponRate / 100.0;
        }
    }

    public static class DividendStock extends AbstractAsset {
        private double expectedGrowthRate;
        private double dividendRate;
        private double taxRate;

        public DividendStock(String ticker, double investedAmount,
                             double expectedGrowthRate,
                             double dividendRate,
                             double taxRate) {
            super(ticker, investedAmount);
            this.expectedGrowthRate = Math.max(0, expectedGrowthRate);
            this.dividendRate = Math.max(0, dividendRate);
            this.taxRate = Math.max(0, Math.min(1, taxRate));
        }

        @Override
        public double calculateAnnualReturn() {
            double priceGrowth =
                    investedAmount * expectedGrowthRate / 100.0;

            double dividends =
                    investedAmount * dividendRate / 100.0;

            return priceGrowth + dividends * (1.0 - taxRate);
        }
    }

    public static class InvestmentPortfolio {
        private final String investorName;
        private final AbstractAsset[] assets;
        private int count;

        public InvestmentPortfolio(String investorName, int maxAssets) {
            this.investorName = investorName;
            this.assets = new AbstractAsset[Math.max(0, maxAssets)];
            this.count = 0;
        }

        public boolean addAsset(AbstractAsset asset) {
            if (asset == null || count >= assets.length) {
                return false;
            }

            assets[count++] = asset;
            return true;
        }

        public double getTotalInvested() {
            double total = 0;

            for (int i = 0; i < count; i++) {
                total += assets[i].getInvestedAmount();
            }

            return total;
        }

        public double getExpectedAnnualProfit() {
            double total = 0;

            for (int i = 0; i < count; i++) {
                total += assets[i].calculateAnnualReturn();
            }

            return total;
        }

        public double getTotalPortfolioValue() {
            return getTotalInvested() + getExpectedAnnualProfit();
        }

        public void printReport() {
            System.out.println("===== INVESTMENT PORTFOLIO =====");
            System.out.println("Investor: " + investorName);

            for (int i = 0; i < count; i++) {
                System.out.println(assets[i]);
            }

            System.out.println("-------------------------------");
            System.out.println("Total invested: " + getTotalInvested());
            System.out.println("Annual profit: " +
                    getExpectedAnnualProfit());
            System.out.println("Portfolio value: " +
                    getTotalPortfolioValue());
            System.out.println("===============================");
        }
    }

    public static void main(String[] args) {

        InvestmentPortfolio portfolio =
                new InvestmentPortfolio("Student", 5);

        GovernmentBond bond =
                new GovernmentBond("UAH-BOND", 10000, 15.5);

        DividendStock stock =
                new DividendStock("AAPL", 5000, 8, 4, 0.19);

        portfolio.addAsset(bond);
        portfolio.addAsset(stock);

        portfolio.printReport();
    }
}

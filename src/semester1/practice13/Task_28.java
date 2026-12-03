package semester1.practice13;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Task_28 {

    static class Transaction {

        private String client;
        private double amount;

        public Transaction(String client, double amount) {
            this.client = client;
            this.amount = amount;
        }

        public String getClient() {
            return client;
        }

        public double getAmount() {
            return amount;
        }
    }

    public static void main(String[] args) {

        ArrayList<Transaction> transactions = new ArrayList<>();

        transactions.add(new Transaction("Анна", 1000));
        transactions.add(new Transaction("Олег", 500));
        transactions.add(new Transaction("Марія", 1500));
        transactions.add(new Transaction("Анна", -200));
        transactions.add(new Transaction("Олег", -100));
        transactions.add(new Transaction("Марія", -300));
        transactions.add(new Transaction("Анна", 400));
        transactions.add(new Transaction("Олег", 700));

        HashMap<String, Double> finalBalances = new HashMap<>();
        HashMap<String, Integer> txCounts = new HashMap<>();

        for (Transaction tx : transactions) {

            String client = tx.getClient();
            double amount = tx.getAmount();

            finalBalances.put(
                    client,
                    finalBalances.getOrDefault(client, 0.0) + amount
            );

            txCounts.put(
                    client,
                    txCounts.getOrDefault(client, 0) + 1
            );
        }

        String richestClient = "";
        double maxBalance = Double.NEGATIVE_INFINITY;

        System.out.println("Банківський звіт:");

        for (Map.Entry<String, Double> entry
                : finalBalances.entrySet()) {

            String client = entry.getKey();
            double balance = entry.getValue();

            System.out.printf(
                    "%s: баланс %.2f грн, операцій: %d%n",
                    client, balance, txCounts.get(client)
            );

            if (balance > maxBalance) {
                maxBalance = balance;
                richestClient = client;
            }
        }

        System.out.println("\nКлієнт із найбільшим балансом: "
                + richestClient);

        System.out.println("Його баланс: " + maxBalance + " грн");
    }
}

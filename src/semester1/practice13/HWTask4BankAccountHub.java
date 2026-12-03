package semester1.practice13;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

abstract class Account {
    private String iban;
    private String owner;
    protected double balance;

    public Account(String iban, String owner, double initialBalance) {
        this.iban = iban;
        this.owner = owner;
        this.balance = initialBalance;
    }

    public String getIban() {
        return iban;
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }

        balance += amount;
        return true;
    }

    public abstract boolean withdraw(double amount);

    public abstract String getAccountType();
}

class StandardAccount extends Account {

    public StandardAccount(String iban, String owner, double initialBalance) {
        super(iban, owner, initialBalance);
    }

    @Override
    public boolean withdraw(double amount) {
        double total = amount * 1.01;

        if (amount > 0 && balance >= total) {
            balance -= total;
            return true;
        }

        return false;
    }

    @Override
    public String getAccountType() {
        return "Standard";
    }
}

class SavingsAccount extends Account {

    public SavingsAccount(String iban, String owner, double initialBalance) {
        super(iban, owner, initialBalance);
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount > 0 && balance - amount >= 1000.0) {
            balance -= amount;
            return true;
        }

        return false;
    }

    @Override
    public String getAccountType() {
        return "Savings";
    }
}

class Bank {
    private HashMap<String, Account> accounts = new HashMap<>();
    private HashMap<String, Integer> txCountByIban = new HashMap<>();

    public boolean openAccount(Account acc) {
        if (acc == null || accounts.containsKey(acc.getIban())) {
            return false;
        }

        accounts.put(acc.getIban(), acc);
        txCountByIban.put(acc.getIban(), 0);

        return true;
    }

    public boolean transfer(String fromIban, String toIban, double amount) {
        Account from = accounts.get(fromIban);
        Account to = accounts.get(toIban);

        if (from == null || to == null || fromIban.equals(toIban)) {
            return false;
        }

        if (!from.withdraw(amount)) {
            return false;
        }

        to.deposit(amount);

        txCountByIban.put(
                fromIban,
                txCountByIban.getOrDefault(fromIban, 0) + 1
        );

        txCountByIban.put(
                toIban,
                txCountByIban.getOrDefault(toIban, 0) + 1
        );

        return true;
    }

    public int closeZeroBalanceAccounts() {
        int closedCount = 0;
        StringBuilder closedIbans = new StringBuilder();

        Iterator<Map.Entry<String, Account>> iterator =
                accounts.entrySet().iterator();

        while (iterator.hasNext()) {
            Map.Entry<String, Account> entry = iterator.next();

            if (Double.compare(entry.getValue().getBalance(), 0.0) == 0) {
                if (closedIbans.length() > 0) {
                    closedIbans.append(", ");
                }

                closedIbans.append(entry.getKey());

                txCountByIban.remove(entry.getKey());
                iterator.remove();
                closedCount++;
            }
        }

        System.out.println(
                "  🗑️ Закрито рахунків із балансом 0.00: "
                        + closedCount + " (" + closedIbans + ")"
        );

        return closedCount;
    }

    public HashMap<String, Double> getBalanceByOwner() {
        HashMap<String, Double> balances = new HashMap<>();

        for (Account account : accounts.values()) {
            String owner = account.getOwner();

            balances.put(
                    owner,
                    balances.getOrDefault(owner, 0.0)
                            + account.getBalance()
            );
        }

        return balances;
    }

    public HashMap<String, Integer> getTxCountsCopy() {
        return new HashMap<>(txCountByIban);
    }

    public void printActiveAccounts() {
        System.out.println("\n--- Активні рахунки та лічильники операцій ---");

        // TreeMap використовується лише для впорядкованого виведення.
        Map<String, Account> sortedAccounts = new TreeMap<>(accounts);

        for (Map.Entry<String, Account> entry : sortedAccounts.entrySet()) {
            Account account = entry.getValue();

            System.out.printf(
                    "  • %s [%-8s | %s]: %8.2f грн | Операцій: %d%n",
                    entry.getKey(),
                    account.getAccountType(),
                    account.getOwner(),
                    account.getBalance(),
                    txCountByIban.getOrDefault(entry.getKey(), 0)
            );
        }
    }
}

public class HWTask4BankAccountHub {

    public static void main(String[] args) {

        Bank bank = new Bank();

        System.out.println(
                "================ 💳 БАНКІВСЬКА СИСТЕМА (HASHMAP + ООП) ================"
        );

        // 1. Відкриття рахунків
        bank.openAccount(
                new StandardAccount("UA-01", "Ірина", 5050.0)
        );

        bank.openAccount(
                new SavingsAccount("UA-02", "Ірина", 3000.0)
        );

        bank.openAccount(
                new StandardAccount("UA-03", "Богдан", 2000.0)
        );

        bank.openAccount(
                new StandardAccount("UA-04", "Олег", 0.0)
        );

        // 2. Виконання переказів
        System.out.println("--- Виконання переказів ---");

        if (bank.transfer("UA-01", "UA-03", 1000.0)) {
            System.out.println(
                    "  ✅ Переказ UA-01 -> UA-03 на 1000.00 грн виконано "
                            + "(з комісією 1%: списано 1010.00)"
            );
        } else {
            System.out.println("  ❌ Переказ UA-01 -> UA-03 відхилено");
        }

        if (bank.transfer("UA-02", "UA-03", 2500.0)) {
            System.out.println(
                    "  ✅ Переказ UA-02 -> UA-03 на 2500.00 грн виконано"
            );
        } else {
            System.out.println(
                    "  ❌ Відхилено переказ UA-02 -> UA-03 на 2500.00 грн "
                            + "(порушення мін. залишку 1000.00)"
            );
        }

        if (bank.transfer("UA-02", "UA-01", 1500.0)) {
            System.out.println(
                    "  ✅ Переказ UA-02 -> UA-01 на 1500.00 грн виконано "
                            + "(Savings: комісія 0%)"
            );
        } else {
            System.out.println("  ❌ Переказ UA-02 -> UA-01 відхилено");
        }

        // 3. Закриття порожніх рахунків
        System.out.println(
                "\n--- Закриття порожніх рахунків через Iterator ---"
        );

        bank.closeZeroBalanceAccounts();

        // 4. Виведення активних рахунків
        bank.printActiveAccounts();

        // 5. Підсумок по власниках
        System.out.println(
                "\n--- Сумарний капітал по власниках (HashMap) ---"
        );

        HashMap<String, Double> ownerBalances = bank.getBalanceByOwner();

        double totalFund = 0.0;

        // TreeMap забезпечує зручний порядок виведення.
        Map<String, Double> sortedBalances = new TreeMap<>(ownerBalances);

        for (Map.Entry<String, Double> entry : sortedBalances.entrySet()) {
            System.out.printf(
                    "  • %s: %8.2f грн%n",
                    entry.getKey(),
                    entry.getValue()
            );

            totalFund += entry.getValue();
        }

        System.out.printf(
                "  💰 Загальний фонд банку: %.2f грн%n",
                totalFund
        );

        // 6. Копія лічильників операцій
        HashMap<String, Integer> txCounts = bank.getTxCountsCopy();

        System.out.println("\nЛічильники операцій: " + txCounts);

        System.out.println("========================================");
    }
}

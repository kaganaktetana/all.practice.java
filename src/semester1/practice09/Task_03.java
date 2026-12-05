package semester1.practice09;

public class Task_03 {
    private final String walletAddress;
    private String secretRecoveryPhrase;
    private double btcBalance;
    private boolean locked;

    public Task_03(String walletAddress, String secretRecoveryPhrase,
                   double btcBalance) {
        this.walletAddress = walletAddress;
        this.secretRecoveryPhrase = secretRecoveryPhrase;
        this.btcBalance = Math.max(0, btcBalance);
        this.locked = true;
    }

    public boolean unlock(String phrase) {
        if (secretRecoveryPhrase.equals(phrase)) {
            locked = false;
            return true;
        }
        return false;
    }

    public void lock() {
        locked = true;
    }

    public boolean sendBtc(double amount, String destination) {
        if (!locked && amount > 0 && btcBalance >= amount
                && destination != null && !destination.isBlank()) {
            btcBalance -= amount;
            System.out.println("Sent " + amount + " BTC to " + destination);
            return true;
        }

        return false;
    }

    @Override
    public String toString() {
        return "Wallet address: " + walletAddress +
                ", Locked: " + locked +
                ", BTC balance: " + btcBalance;
    }

    public static void main(String[] args) {

        Task_03 wallet = new Task_03(
                "BTC-123456789",
                "mySecret123",
                2.5
        );

        System.out.println("=== CRYPTO WALLET ===");
        System.out.println(wallet);

        System.out.println("\nUnlocking wallet...");

        if (wallet.unlock("mySecret123")) {
            System.out.println("Wallet unlocked successfully!");
        } else {
            System.out.println("Wrong recovery phrase!");
        }

        System.out.println("\nSending BTC...");
        wallet.sendBtc(0.5, "BTC-987654321");

        System.out.println("\nWallet after transaction:");
        System.out.println(wallet);

        wallet.lock();

        System.out.println("\nWallet locked!");
        System.out.println(wallet);
    }
}

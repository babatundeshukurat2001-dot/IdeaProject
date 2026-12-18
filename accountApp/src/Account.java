
public class Account {

    private int balance;
    private final String pin;

    public Account(String pin) {
        if (pin == null || pin.length() != 4) {
            throw new IllegalArgumentException("PIN must be four characters long");
        }
        this.pin = pin;
        this.balance = 0;
    }

    public void deposit(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Deposit amount cannot be negative");
        }

        if (amount == 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than zero");
        }

        balance += amount;
    }

    public boolean withdraw(int amount, String inputPin) {

        if (amount < 0) {
            throw new IllegalArgumentException("Withdrawal amount cannot be negative");
        }

        if (!pin.equals(inputPin)) {
            return false;
        }

        if (amount == 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero");
        }

        if (amount > balance) {
            return false;
        }

        balance -= amount;
        return true;
    }

    public int getBalance(String inputPin) {

        if (!pin.equals(inputPin)) {
            throw new SecurityException("Incorrect PIN");
        }

        return balance;
    }
}

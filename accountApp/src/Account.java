
public class Account {

    private String pin;
    private int balance;

    public Account(String pin) {

        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException(
                    "PIN must contain exactly four digits"
            );
        }

        this.pin = pin;
        this.balance = 0;
    }


    public boolean verifyPin(String pin) {
        return this.pin.equals(pin);
    }


    public void deposit(int amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Deposit amount must be positive"
            );
        }

        balance += amount;
    }


    public boolean withdraw(int amount, String pin) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Withdrawal amount must be positive"
            );
        }

        if (!verifyPin(pin)) {
            throw new SecurityException("Incorrect PIN");
        }

        if (amount > balance) {
            return false;
        }

        balance -= amount;
        return true;
    }


    public int getBalance(String pin) {

        if (!verifyPin(pin)) {
            throw new SecurityException("Incorrect PIN");
        }

        return balance;
    }
}


import java.util.ArrayList;

public class Bank {

    private ArrayList<Account> accounts = new ArrayList<>();


    public void registerAccount(String pin) {

        Account account = new Account(pin);

        if (findAccount(pin) != null) {
            throw new IllegalArgumentException(
                    "Account with this PIN already exists"
            );
        }

        accounts.add(account);
    }


    public int getNumberOfAccounts() {
        return accounts.size();
    }


    private Account findAccount(String pin) {

        for (Account account : accounts) {

            if (account.verifyPin(pin)) {
                return account;
            }
        }

        return null;
    }


    public void deposit(int amount, String pin) {

        Account account = findAccount(pin);

        if (account == null) {
            throw new SecurityException("Account not found");
        }

        account.deposit(amount);
    }

    public boolean withdraw(int amount, String pin) {

        Account account = findAccount(pin);

        if (account == null) {
            return false;
        }

        return account.withdraw(amount, pin);
    }


    public int getBalance(String pin) {

        Account account = findAccount(pin);

        if (account == null) {
            return -1;
        }

        return account.getBalance(pin);
    }


    public boolean transfer(int amount, String senderPin,
                            String receiverPin) {

        Account sender = findAccount(senderPin);
        Account receiver = findAccount(receiverPin);

        if (sender == null || receiver == null) {
            return false;
        }

        if (amount <= 0) {
            return false;
        }


        if (sender == receiver) {
            return false;
        }

        if (!sender.withdraw(amount, senderPin)) {
            return false;
        }

        receiver.deposit(amount);

        return true;
    }
}

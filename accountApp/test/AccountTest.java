
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AccountTest {

    @Test
    public void testThatICanCreateAnAccount() {

        Account account = new Account("1234");

        assertNotNull(account);
        assertEquals(0, account.getBalance("1234"));
    }

    @Test
    public void testDeposit200_BalanceIs200() {

        Account account = new Account("1234");

        account.deposit(200);

        assertEquals(200, account.getBalance("1234"));
    }

    @Test
    public void testDeposit_NegativeAmount_ThrowsException() {

        Account account = new Account("1234");

        assertThrows(IllegalArgumentException.class, () -> {
            account.deposit(-50);
        });

        assertEquals(0, account.getBalance("1234"));
    }

    @Test
    public void testDeposit_ZeroAmount_ThrowsException() {

        Account account = new Account("1234");

        assertThrows(IllegalArgumentException.class, () -> {
            account.deposit(0);
        });

        assertEquals(0, account.getBalance("1234"));
    }

    @Test
    public void testMultipleDeposits_BalanceIs600() {

        Account account = new Account("1234");

        account.deposit(200);
        account.deposit(400);

        assertEquals(600, account.getBalance("1234"));
    }

    @Test
    public void testWithdraw_WithoutDeposit_BalanceStaysZero() {

        Account account = new Account("1234");

        assertFalse(account.withdraw(50, "1234"));

        assertEquals(0, account.getBalance("1234"));
    }

    @Test
    public void testDeposit500_Withdraw400_BalanceIs100() {

        Account account = new Account("1234");

        account.deposit(500);

        assertTrue(account.withdraw(400, "1234"));

        assertEquals(100, account.getBalance("1234"));
    }

    @Test
    public void testWithdraw_NegativeAmount_ThrowsException() {

        Account account = new Account("1234");

        assertThrows(IllegalArgumentException.class, () -> {
            account.withdraw(-50, "1234");
        });

        assertEquals(0, account.getBalance("1234"));
    }

    @Test
    public void testWithdraw_ZeroAmount_ThrowsException() {

        Account account = new Account("1234");

        assertThrows(IllegalArgumentException.class, () -> {
            account.withdraw(0, "1234");
        });
    }

    @Test
    public void testWithdraw_WrongPin_ThrowsSecurityException() {

        Account account = new Account("1234");

        account.deposit(500);

        assertThrows(SecurityException.class, () -> {
            account.withdraw(200, "2001");
        });

        assertEquals(500, account.getBalance("1234"));
    }

    @Test
    public void testGetBalance_WrongPin_ThrowsSecurityException() {

        Account account = new Account("1234");

        account.deposit(100);

        assertThrows(SecurityException.class, () -> {
            account.getBalance("0000");
        });
    }

    @Test
    public void testCreateAccount_InvalidPin_ThrowsException() {

        assertThrows(IllegalArgumentException.class, () -> {
            new Account("12");
        });
    }

    @Test
    public void testCreateAccount_NullPin_ThrowsException() {

        assertThrows(IllegalArgumentException.class, () -> {
            new Account(null);
        });
    }
}

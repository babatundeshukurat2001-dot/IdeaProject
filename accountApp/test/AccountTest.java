
import org.testng.annotations.Test;

import static org.testng.Assert.assertThrows;
import static org.testng.AssertJUnit.*;

public class AccountTest {

    @Test
    public void testThatIHaveAnAccount_BalanceIsZero_Deposited200_BalanceIs200() {
        Account opeyemi = new Account("1234");

        assertEquals(0, opeyemi.getBalance("1234"));

        opeyemi.deposit(200);

        assertEquals(200, opeyemi.getBalance("1234"));
    }

    @Test
    public void testDeposit_NegativeAmount_ThrowsException() {
        Account opeyemi = new Account("1234");

        assertThrows(IllegalArgumentException.class, () -> opeyemi.deposit(-50));
    }

    @Test
    public void testDeposit_ZeroAmount_ThrowsException() {
        Account opeyemi = new Account("1234");

        assertThrows(IllegalArgumentException.class, () -> opeyemi.deposit(0));
    }

    @Test
    public void testMultipleDeposits_BalanceIs600() {
        Account opeyemi = new Account("1234");

        opeyemi.deposit(200);
        opeyemi.deposit(400);

        assertEquals(600, opeyemi.getBalance("1234"));
    }

    @Test
    public void testWithdraw_WithoutDeposit_BalanceStays0() {
        Account opeyemi = new Account("1234");

        assertEquals(0, opeyemi.getBalance("1234"));
        assertFalse(opeyemi.withdraw(50, "1234"));
        assertEquals(0, opeyemi.getBalance("1234"));
    }

    @Test
    public void testDeposit500_Withdraw400_BalanceIs100() {
        Account opeyemi = new Account("1234");

        opeyemi.deposit(500);

        assertTrue(opeyemi.withdraw(400, "1234"));
        assertEquals(100, opeyemi.getBalance("1234"));
    }

    @Test
    public void testWithdraw_NegativeAmount_ThrowsException() {
        Account opeyemi = new Account("1234");

        assertThrows(IllegalArgumentException.class, () -> opeyemi.withdraw(-50, "1234"));
    }

    @Test
    public void testWithdraw_ZeroAmount_ThrowsException() {
        Account opeyemi = new Account("1234");

        assertThrows(IllegalArgumentException.class, () -> opeyemi.withdraw(0, "1234"));
    }

    @Test
    public void testWithdraw_WrongPin_ReturnsFalse() {
        Account opeyemi = new Account("1234");

        opeyemi.deposit(500);

        assertFalse(opeyemi.withdraw(200, "2001"));
        assertEquals(500, opeyemi.getBalance("1234"));
    }

    @Test
    public void testGetBalance_WrongPin_ThrowsException() {
        Account opeyemi = new Account("1234");

        opeyemi.deposit(100);

        assertThrows(SecurityException.class, () -> opeyemi.getBalance("0000"));
    }

    @Test
    public void testCreateAccount_WithFourDigitPin_AccountCreated() {
        Account opeyemi = new Account("1234");

        assertEquals(0, opeyemi.getBalance("1234"));
    }

    @Test
    public void testCreateAccount_WithInvalidPin_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new Account("123"));
    }

    @Test
    public void testWithdraw_WithCorrectPin_WithdrawalSuccessful() {
        Account opeyemi = new Account("1234");

        opeyemi.deposit(500);

        assertTrue(opeyemi.withdraw(200, "1234"));
        assertEquals(300, opeyemi.getBalance("1234"));
    }
}

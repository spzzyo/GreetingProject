import org.example.SavingsAcc;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SavingsAccTest {

    @Test
    public void testSavingsAccValidInitialBalance() {
        double initialBalance = 1000.0;
        SavingsAcc savingsAcc = new SavingsAcc(initialBalance);
        assertEquals(initialBalance, savingsAcc.getBalance());
    }

    @Test
    public void testSavingsAccInvalidInitialBalance() {
        double initialBalance = -1000.0;
        assertThrows(IllegalArgumentException.class, () -> new SavingsAcc(initialBalance));
    }

    @Test
    public void testDepositValidAmount() {
        double initialBalance = 1000.0;
        double depositAmount = 500.0;
        SavingsAcc savingsAcc = new SavingsAcc(initialBalance);
        savingsAcc.deposit(depositAmount);
        assertEquals(initialBalance + depositAmount, savingsAcc.getBalance());
    }

    @Test
    public void testDepositInvalidAmount() {
        double initialBalance = 1000.0;
        double depositAmount = -500.0;
        SavingsAcc savingsAcc = new SavingsAcc(initialBalance);
        assertThrows(IllegalArgumentException.class, () -> savingsAcc.deposit(depositAmount));
    }

    @Test
    public void testDepositZeroAmount() {
        double initialBalance = 1000.0;
        double depositAmount = 0.0;
        SavingsAcc savingsAcc = new SavingsAcc(initialBalance);
        assertThrows(IllegalArgumentException.class, () -> savingsAcc.deposit(depositAmount));
    }

    @Test
    public void testWithdrawValidAmount() {
        double initialBalance = 1000.0;
        double withdrawAmount = 500.0;
        SavingsAcc savingsAcc = new SavingsAcc(initialBalance);
        savingsAcc.withdraw(withdrawAmount);
        assertEquals(initialBalance - withdrawAmount, savingsAcc.getBalance());
    }

    @Test
    public void testWithdrawInvalidAmount() {
        double initialBalance = 1000.0;
        double withdrawAmount = -500.0;
        SavingsAcc savingsAcc = new SavingsAcc(initialBalance);
        assertThrows(IllegalArgumentException.class, () -> savingsAcc.withdraw(withdrawAmount));
    }

    @Test
    public void testWithdrawZeroAmount() {
        double initialBalance = 1000.0;
        double withdrawAmount = 0.0;
        SavingsAcc savingsAcc = new SavingsAcc(initialBalance);
        assertThrows(IllegalArgumentException.class, () -> savingsAcc.withdraw(withdrawAmount));
    }

    @Test
    public void testWithdrawInsufficientBalance() {
        double initialBalance = 1000.0;
        double withdrawAmount = 1500.0;
        SavingsAcc savingsAcc = new SavingsAcc(initialBalance);
        assertThrows(IllegalArgumentException.class, () -> savingsAcc.withdraw(withdrawAmount));
    }

    @Test
    public void testGetBalance() {
        double initialBalance = 1000.0;
        SavingsAcc savingsAcc = new SavingsAcc(initialBalance);
        assertEquals(initialBalance, savingsAcc.getBalance());
    }
}


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class Demo02_Exception_Testing {
    @Test
    void testWithdrawInsufficientFunds() {
        Demo02_BankAccount account = new Demo02_BankAccount("123", 100.0);

        Exception ex = assertThrows(IllegalArgumentException.class, () -> {
            account.withdraw(200.0);
        });

        assertEquals("Insufficient balance", ex.getMessage());
    }

    @Test
    void testDepositNegativeAmountThrowsException() {
        Demo02_BankAccount account = new Demo02_BankAccount("123", 100.0);

        Exception ex = assertThrows(IllegalArgumentException.class, () -> {
            account.deposit(-50.0);
        });

        assertEquals("Deposit must be positive", ex.getMessage());
    }

    @Test
    void testWithdrawNegativeAmountThrowsException() {
        Demo02_BankAccount account = new Demo02_BankAccount("123", 100.0);

        Exception ex = assertThrows(IllegalArgumentException.class, () -> {
            account.withdraw(-50.0);
        });

        assertEquals("Withdrawal amount must be positive", ex.getMessage());
    }
}

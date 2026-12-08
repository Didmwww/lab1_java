package ua.kpi.comsys.dop;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class TransactionProcessorTest {

    private final TransactionProcessor processor = new TransactionProcessor();

    @Test
    void testProcessDeposit() {
        Transaction tx = new Deposit("UA123456", new BigDecimal("500.00"));
        String expected = """
                Transaction Type: DEPOSIT
                Account: UA123456
                Amount: 500.00 USD""";
        assertEquals(expected, processor.process(tx));
    }

    @Test
    void testProcessWithdrawal() {
        Transaction tx = new Withdrawal("UA123456", new BigDecimal("45.50"), "Groceries");
        String expected = """
                Transaction Type: WITHDRAWAL
                Account: UA123456
                Category: Groceries
                Amount: 45.50 USD""";
        assertEquals(expected, processor.process(tx));
    }

    @Test
    void testProcessTransfer() {
        Transaction tx = new Transfer("UA111111", "UA222222", new BigDecimal("1200.00"));
        String expected = """
                Transaction Type: TRANSFER
                From: UA111111
                To: UA222222
                Amount: 1200.00 USD""";
        assertEquals(expected, processor.process(tx));
    }

    @Test
    void testProcessNullThrowsException() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> processor.process(null)
        );
        assertEquals("Transaction cannot be null", ex.getMessage());
    }

    @Test
    void testDepositValidation() {
        assertThrows(IllegalArgumentException.class, () -> new Deposit(null, BigDecimal.TEN));
        assertThrows(IllegalArgumentException.class, () -> new Deposit("   ", BigDecimal.TEN));
        assertThrows(IllegalArgumentException.class, () -> new Deposit("UA1", null));
        assertThrows(IllegalArgumentException.class, () -> new Deposit("UA1", BigDecimal.ZERO));
        assertThrows(IllegalArgumentException.class, () -> new Deposit("UA1", new BigDecimal("-10")));
    }

    @Test
    void testWithdrawalValidation() {
        assertThrows(IllegalArgumentException.class, () -> new Withdrawal(null, BigDecimal.TEN, "Food"));
        assertThrows(IllegalArgumentException.class, () -> new Withdrawal("", BigDecimal.TEN, "Food"));
        assertThrows(IllegalArgumentException.class, () -> new Withdrawal("UA1", null, "Food"));
        assertThrows(IllegalArgumentException.class, () -> new Withdrawal("UA1", BigDecimal.ZERO, "Food"));
        assertThrows(IllegalArgumentException.class, () -> new Withdrawal("UA1", new BigDecimal("-5"), "Food"));
        assertThrows(IllegalArgumentException.class, () -> new Withdrawal("UA1", BigDecimal.TEN, null));
        assertThrows(IllegalArgumentException.class, () -> new Withdrawal("UA1", BigDecimal.TEN, "  "));
    }

    @Test
    void testTransferValidation() {
        assertThrows(IllegalArgumentException.class, () -> new Transfer(null, "UA2", BigDecimal.TEN));
        assertThrows(IllegalArgumentException.class, () -> new Transfer(" ", "UA2", BigDecimal.TEN));
        assertThrows(IllegalArgumentException.class, () -> new Transfer("UA1", null, BigDecimal.TEN));
        assertThrows(IllegalArgumentException.class, () -> new Transfer("UA1", "", BigDecimal.TEN));
        assertThrows(IllegalArgumentException.class, () -> new Transfer("UA1", "UA2", null));
        assertThrows(IllegalArgumentException.class, () -> new Transfer("UA1", "UA2", BigDecimal.ZERO));
        assertThrows(IllegalArgumentException.class, () -> new Transfer("UA1", "UA2", new BigDecimal("-1")));
    }
}
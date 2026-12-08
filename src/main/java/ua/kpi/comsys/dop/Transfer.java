package ua.kpi.comsys.dop;

import java.math.BigDecimal;

public record Transfer(String fromAccount, String toAccount, BigDecimal amount) implements Transaction {
    public Transfer {
        if (fromAccount == null || fromAccount.isBlank()) {
            throw new IllegalArgumentException("From account cannot be null or blank");
        }
        if (toAccount == null || toAccount.isBlank()) {
            throw new IllegalArgumentException("To account cannot be null or blank");
        }
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0");
        }
    }
}
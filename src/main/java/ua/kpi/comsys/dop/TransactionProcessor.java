package ua.kpi.comsys.dop;

public class TransactionProcessor {

    public String process(Transaction transaction) {
        if (transaction == null) {
            throw new IllegalArgumentException("Transaction cannot be null");
        }

        return switch (transaction) {
            case Deposit(var accountId, var amount) -> """
                    Transaction Type: DEPOSIT
                    Account: %s
                    Amount: %s USD""".formatted(accountId, amount);
            case Withdrawal(var accountId, var amount, var category) -> """
                    Transaction Type: WITHDRAWAL
                    Account: %s
                    Category: %s
                    Amount: %s USD""".formatted(accountId, category, amount);
            case Transfer(var fromAccount, var toAccount, var amount) -> """
                    Transaction Type: TRANSFER
                    From: %s
                    To: %s
                    Amount: %s USD""".formatted(fromAccount, toAccount, amount);
        };
    }
}
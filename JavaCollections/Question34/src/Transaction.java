// --- 1. Data Model ---
enum TransactionType {
    DEPOSIT, WITHDRAWAL, TRANSFER
}

public record Transaction(
        int transactionId,
        String accountId,
        double amount,
        TransactionType type,
        int priority,
        long timestamp
) {
    public Transaction {
        if (accountId == null || accountId.isBlank()) {
            throw new IllegalArgumentException("Account ID cannot be null or blank");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Transaction amount must be positive");
        }
        if (type == null) {
            throw new IllegalArgumentException("Transaction type cannot be null");
        }
    }

    // Equality and hashing strictly based on transactionId
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Transaction that)) return false;
        return transactionId == that.transactionId;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(transactionId);
    }
}


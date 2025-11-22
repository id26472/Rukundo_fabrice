package _26472.q6;

import java.time.LocalDate;

public class Transaction extends Customer {
    private String transactionId;
    private String transactionType;
    private double amount;

    public Transaction(int id, LocalDate createdDate, LocalDate updatedDate,
                       String bankName, String branchCode, String address,
                       String accountNumber, String accountType, double balance,
                       String customerName, String email, String phoneNumber,
                       String transactionId, String transactionType, double amount)
            throws BankingDataException {
        super(id, createdDate, updatedDate, bankName, branchCode, address, accountNumber, accountType, balance,
                customerName, email, phoneNumber);
        if (transactionId == null || transactionId.trim().isEmpty()) throw new BankingDataException("Transaction ID required");
        if (transactionType == null || transactionType.trim().isEmpty()) throw new BankingDataException("Transaction Type required");
        if (amount <= 0) throw new BankingDataException("Transaction Amount must be > 0");
        this.transactionId = transactionId;
        this.transactionType = transactionType;
        this.amount = amount;
    }

    public String getTransactionId() { return transactionId; }
    public String getTransactionType() { return transactionType; }
    public double getAmount() { return amount; }
}
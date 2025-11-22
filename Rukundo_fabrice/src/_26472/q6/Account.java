package _26472.q6;

import java.time.LocalDate;

public class Account extends Bank {
    private String accountNumber;
    private String accountType;
    private double balance;

    public Account(int id, LocalDate createdDate, LocalDate updatedDate,
                   String bankName, String branchCode, String address,
                   String accountNumber, String accountType, double balance)
            throws BankingDataException {
        super(id, createdDate, updatedDate, bankName, branchCode, address);
        if (accountNumber == null || accountNumber.trim().isEmpty()) throw new BankingDataException("Account Number required");
        if (accountType == null || accountType.trim().isEmpty()) throw new BankingDataException("Account Type required");
        if (balance < 0) throw new BankingDataException("Balance must be ≥ 0");
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
    }

    public String getAccountNumber() { return accountNumber; }
    public String getAccountType() { return accountType; }
    public double getBalance() { return balance; }
}

package _26472.q6;

import java.time.LocalDate;

public class Loan extends Withdrawal {
    private double loanAmount;
    private double interestRate;
    private int duration;

    public Loan(int id, LocalDate createdDate, LocalDate updatedDate,
                String bankName, String branchCode, String address,
                String accountNumber, String accountType, double balance,
                String customerName, String email, String phoneNumber,
                String transactionId, String transactionType, double amount,
                double depositAmount, LocalDate depositDate,
                double withdrawalAmount, LocalDate withdrawalDate,
                double loanAmount, double interestRate, int duration)
            throws BankingDataException {
        super(id, createdDate, updatedDate, bankName, branchCode, address, accountNumber, accountType, balance,
                customerName, email, phoneNumber, transactionId, transactionType, amount, depositAmount, depositDate,
                withdrawalAmount, withdrawalDate);
        if (loanAmount <= 0) throw new BankingDataException("Loan amount must be > 0");
        if (interestRate <= 0) throw new BankingDataException("Interest rate must be > 0");
        if (duration <= 0) throw new BankingDataException("Duration must be > 0");
        this.loanAmount = loanAmount;
        this.interestRate = interestRate;
        this.duration = duration;
    }

    public double getLoanAmount() { return loanAmount; }
    public double getInterestRate() { return interestRate; }
    public int getDuration() { return duration; }
}
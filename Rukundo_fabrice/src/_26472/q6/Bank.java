package _26472.q6;

import java.time.LocalDate;

public class Bank extends Entity {
    private String bankName;
    private String branchCode;
    private String address;

    public Bank(int id, LocalDate createdDate, LocalDate updatedDate, String bankName, String branchCode, String address)
            throws BankingDataException {
        super(id, createdDate, updatedDate);
        if (bankName == null || bankName.trim().isEmpty()) throw new BankingDataException("Bank name required");
        if (branchCode == null || branchCode.length() < 3) throw new BankingDataException("Branch code ≥ 3 chars");
        if (address == null || address.trim().isEmpty()) throw new BankingDataException("Address required");
        this.bankName = bankName;
        this.branchCode = branchCode;
        this.address = address;
    }

    public String getBankName() { return bankName; }
    public String getBranchCode() { return branchCode; }
    public String getAddress() { return address; }
}
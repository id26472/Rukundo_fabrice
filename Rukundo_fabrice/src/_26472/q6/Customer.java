package _26472.q6;

import java.time.LocalDate;

public class Customer extends Account {
    private String customerName;
    private String email;
    private String phoneNumber;

    public Customer(int id, LocalDate createdDate, LocalDate updatedDate,
                    String bankName, String branchCode, String address,
                    String accountNumber, String accountType, double balance,
                    String customerName, String email, String phoneNumber)
            throws BankingDataException {
        super(id, createdDate, updatedDate, bankName, branchCode, address, accountNumber, accountType, balance);
        if (customerName == null || customerName.trim().isEmpty()) throw new BankingDataException("Customer name required");
        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$")) throw new BankingDataException("Invalid email format");
        if (!phoneNumber.matches("\\d{10}")) throw new BankingDataException("Phone must be 10 digits");
        this.customerName = customerName;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public String getCustomerName() { return customerName; }
    public String getEmail() { return email; }
    public String getPhoneNumber() { return phoneNumber; }
}
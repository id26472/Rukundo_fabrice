package _26472.q3;

import java.time.LocalDate;

public class Company extends Entity {
    private String companyName;
    private String address;
    private String phoneNumber;
    private String email;

    public Company(int id, LocalDate createdDate, LocalDate updatedDate, String companyName, String address, String phoneNumber, String email)
            throws PayrollDataException {
        super(id, createdDate, updatedDate);
        if (companyName == null || companyName.trim().isEmpty()) throw new PayrollDataException("Company name required");
        if (address == null || address.trim().isEmpty()) throw new PayrollDataException("Address required");
        if (!phoneNumber.matches("\\d{10}")) throw new PayrollDataException("Phone must be 10 digits");
        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$")) throw new PayrollDataException("Invalid email format");
        this.companyName = companyName;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public String getCompanyName() { return companyName; }
    public String getAddress() { return address; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getEmail() { return email; }
}
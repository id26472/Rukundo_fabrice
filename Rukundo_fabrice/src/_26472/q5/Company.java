package _26472.q5;

import java.time.LocalDate;

public class Company extends Entity {
    private String companyName;
    private String address;
    private String phoneNumber;

    public Company(int id, LocalDate createdDate, LocalDate updatedDate, String companyName, String address, String phoneNumber)
            throws VehicleRentalDataException {
        super(id, createdDate, updatedDate);
        if (companyName == null || companyName.trim().isEmpty()) throw new VehicleRentalDataException("Company name required");
        if (address == null || address.trim().isEmpty()) throw new VehicleRentalDataException("Address required");
        if (!phoneNumber.matches("\\d{10}")) throw new VehicleRentalDataException("Phone must be 10 digits");
        this.companyName = companyName;
        this.address = address;
        this.phoneNumber = phoneNumber;
    }

    public String getCompanyName() { return companyName; }
    public String getAddress() { return address; }
    public String getPhoneNumber() { return phoneNumber; }
}
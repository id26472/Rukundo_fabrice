package _26472.q5;

import java.time.LocalDate;

public class Customer extends Vehicle {
    private String customerName;
    private String licenseNumber;
    private String contactNumber;

    public Customer(int id, LocalDate createdDate, LocalDate updatedDate,
                    String companyName, String address, String phoneNumber,
                    String branchName, String locationCode,
                    String vehicleType, String registrationNumber, double dailyRate,
                    String customerName, String licenseNumber, String contactNumber)
            throws VehicleRentalDataException {
        super(id, createdDate, updatedDate, companyName, address, phoneNumber, branchName, locationCode,
                vehicleType, registrationNumber, dailyRate);
        if (customerName == null || customerName.trim().isEmpty()) throw new VehicleRentalDataException("Customer name required");
        if (licenseNumber == null || licenseNumber.trim().isEmpty()) throw new VehicleRentalDataException("License number required");
        if (!contactNumber.matches("\\d{10}")) throw new VehicleRentalDataException("Contact must be 10 digits");
        this.customerName = customerName;
        this.licenseNumber = licenseNumber;
        this.contactNumber = contactNumber;
    }

    public String getCustomerName() { return customerName; }
    public String getLicenseNumber() { return licenseNumber; }
    public String getContactNumber() { return contactNumber; }
}
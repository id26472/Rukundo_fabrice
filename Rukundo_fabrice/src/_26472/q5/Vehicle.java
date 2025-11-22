package _26472.q5;

import java.time.LocalDate;

public class Vehicle extends Branch {
    private String vehicleType;
    private String registrationNumber;
    private double dailyRate;

    public Vehicle(int id, LocalDate createdDate, LocalDate updatedDate,
                   String companyName, String address, String phoneNumber,
                   String branchName, String locationCode,
                   String vehicleType, String registrationNumber, double dailyRate)
            throws VehicleRentalDataException {
        super(id, createdDate, updatedDate, companyName, address, phoneNumber, branchName, locationCode);
        if (vehicleType == null || vehicleType.trim().isEmpty()) throw new VehicleRentalDataException("Vehicle type required");
        if (registrationNumber == null || registrationNumber.trim().isEmpty()) throw new VehicleRentalDataException("Registration number required");
        if (dailyRate <= 0) throw new VehicleRentalDataException("Daily rate must be > 0");
        this.vehicleType = vehicleType;
        this.registrationNumber = registrationNumber;
        this.dailyRate = dailyRate;
    }

    public String getVehicleType() { return vehicleType; }
    public String getRegistrationNumber() { return registrationNumber; }
    public double getDailyRate() { return dailyRate; }
}
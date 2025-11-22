package _26472.q5;

import java.time.LocalDate;

public class Branch extends Company {
    private String branchName;
    private String locationCode;

    public Branch(int id, LocalDate createdDate, LocalDate updatedDate,
                  String companyName, String address, String phoneNumber,
                  String branchName, String locationCode)
            throws VehicleRentalDataException {
        super(id, createdDate, updatedDate, companyName, address, phoneNumber);
        if (branchName == null || branchName.trim().isEmpty()) throw new VehicleRentalDataException("Branch name required");
        if (locationCode == null || locationCode.trim().isEmpty() || locationCode.length() < 3) throw new VehicleRentalDataException("Location code must be ≥ 3 chars");
        this.branchName = branchName;
        this.locationCode = locationCode;
    }

    public String getBranchName() { return branchName; }
    public String getLocationCode() { return locationCode; }
}
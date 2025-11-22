package _26472.q7;

import java.time.LocalDate;

public class Agency extends Entity {
    private String agencyName;
    private String location;
    private String phoneNumber;

    public Agency(int id, LocalDate createdDate, LocalDate updatedDate, String agencyName, String location, String phoneNumber)
            throws RealEstateDataException {
        super(id, createdDate, updatedDate);
        if (agencyName == null || agencyName.trim().isEmpty()) throw new RealEstateDataException("Agency name required");
        if (location == null || location.trim().isEmpty()) throw new RealEstateDataException("Location required");
        if (!phoneNumber.matches("\\d{10}")) throw new RealEstateDataException("Phone must be 10 digits");
        this.agencyName = agencyName;
        this.location = location;
        this.phoneNumber = phoneNumber;
    }

    public String getAgencyName() { return agencyName; }
    public String getLocation() { return location; }
    public String getPhoneNumber() { return phoneNumber; }
}

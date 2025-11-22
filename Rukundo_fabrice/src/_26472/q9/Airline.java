package _26472.q9;

import java.time.LocalDate;

public class Airline extends Entity {
    private String airlineName;
    private String address;
    private String contactEmail;

    public Airline(int id, LocalDate createdDate, LocalDate updatedDate, String airlineName, String address, String contactEmail)
            throws AirlineDataException {
        super(id, createdDate, updatedDate);
        if (airlineName == null || airlineName.trim().isEmpty()) throw new AirlineDataException("Airline name required");
        if (address == null || address.trim().isEmpty()) throw new AirlineDataException("Address required");
        if (!contactEmail.matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$")) throw new AirlineDataException("Invalid email format");
        this.airlineName = airlineName;
        this.address = address;
        this.contactEmail = contactEmail;
    }

    public String getAirlineName() { return airlineName; }
    public String getAddress() { return address; }
    public String getContactEmail() { return contactEmail; }
}
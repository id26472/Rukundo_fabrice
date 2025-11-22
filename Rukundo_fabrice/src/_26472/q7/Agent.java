package _26472.q7;

import java.time.LocalDate;

public class Agent extends Agency {
    private String agentName;
    private String email;
    private String licenseNumber;

    public Agent(int id, LocalDate createdDate, LocalDate updatedDate,
                 String agencyName, String location, String phoneNumber,
                 String agentName, String email, String licenseNumber)
            throws RealEstateDataException {
        super(id, createdDate, updatedDate, agencyName, location, phoneNumber);
        if (agentName == null || agentName.trim().isEmpty()) throw new RealEstateDataException("Agent name required");
        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$")) throw new RealEstateDataException("Agent email format invalid");
        if (licenseNumber == null || licenseNumber.trim().isEmpty()) throw new RealEstateDataException("Agent license number required");
        this.agentName = agentName;
        this.email = email;
        this.licenseNumber = licenseNumber;
    }

    public String getAgentName() { return agentName; }
    public String getEmail() { return email; }
    public String getLicenseNumber() { return licenseNumber; }
}
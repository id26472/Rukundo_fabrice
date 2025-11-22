package _26472.q7;

import java.time.LocalDate;

public class Buyer extends Seller {
    private String buyerName;
    private String email;

    public Buyer(int id, LocalDate createdDate, LocalDate updatedDate,
                 String agencyName, String location, String phoneNumber,
                 String agentName, String agentEmail, String licenseNumber,
                 String propertyCode, String propertyType, double price,
                 String sellerName, String sellerContact,
                 String buyerName, String buyerEmail)
            throws RealEstateDataException {
        super(id, createdDate, updatedDate, agencyName, location, phoneNumber, agentName, agentEmail, licenseNumber,
                propertyCode, propertyType, price, sellerName, sellerContact);
        if (buyerName == null || buyerName.trim().isEmpty()) throw new RealEstateDataException("Buyer name required");
        if (!buyerEmail.matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$")) throw new RealEstateDataException("Buyer email format invalid");
        this.buyerName = buyerName;
        this.email = buyerEmail;
    }

    public String getBuyerName() { return buyerName; }
    public String getEmail() { return email; }
}

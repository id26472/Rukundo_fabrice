package _26472.q7;

import java.time.LocalDate;

public class Seller extends Property {
    private String sellerName;
    private String contactNumber;

    public Seller(int id, LocalDate createdDate, LocalDate updatedDate,
                  String agencyName, String location, String phoneNumber,
                  String agentName, String email, String licenseNumber,
                  String propertyCode, String propertyType, double price,
                  String sellerName, String contactNumber)
            throws RealEstateDataException {
        super(id, createdDate, updatedDate, agencyName, location, phoneNumber, agentName, email, licenseNumber,
                propertyCode, propertyType, price);
        if (sellerName == null || sellerName.trim().isEmpty()) throw new RealEstateDataException("Seller name required");
        if (contactNumber == null || contactNumber.trim().isEmpty()) throw new RealEstateDataException("Seller contact required");
        this.sellerName = sellerName;
        this.contactNumber = contactNumber;
    }

    public String getSellerName() { return sellerName; }
    public String getContactNumber() { return contactNumber; }
}
package _26472.q10;

import java.time.LocalDate;

public class Store extends Entity {
    private String storeName;
    private String address;
    private String email;

    public Store(int id, LocalDate createdDate, LocalDate updatedDate, String storeName, String address, String email)
            throws ShoppingDataException {
        super(id, createdDate, updatedDate);
        if (storeName == null || storeName.trim().isEmpty()) throw new ShoppingDataException("Store name required");
        if (address == null || address.trim().isEmpty()) throw new ShoppingDataException("Address required");
        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$")) throw new ShoppingDataException("Invalid email format");
        this.storeName = storeName;
        this.address = address;
        this.email = email;
    }

    public String getStoreName() { return storeName; }
    public String getAddress() { return address; }
    public String getEmail() { return email; }
}
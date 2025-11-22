package _26472.q4;

import java.time.LocalDate;

public class Customer extends Room {
    private String customerName;
    private String customerEmail;
    private String contactNumber;

    public Customer(int id, LocalDate createdDate, LocalDate updatedDate,
                    String hotelName, String address, String phoneNumber, String email,
                    String roomNumber, String roomType, double pricePerNight,
                    String customerName, String customerEmail, String contactNumber)
            throws HotelReservationDataException {
        super(id, createdDate, updatedDate, hotelName, address, phoneNumber, email,
                roomNumber, roomType, pricePerNight);
        if (customerName == null || customerName.trim().isEmpty()) throw new HotelReservationDataException("Customer name required");
        if (!customerEmail.matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$")) throw new HotelReservationDataException("Customer email invalid");
        if (!contactNumber.matches("\\d{10}")) throw new HotelReservationDataException("Contact number must be 10 digits");
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.contactNumber = contactNumber;
    }

    public String getCustomerName() { return customerName; }
    public String getCustomerEmail() { return customerEmail; }
    public String getContactNumber() { return contactNumber; }
}
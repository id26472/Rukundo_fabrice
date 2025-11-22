package _26472.q4;

import java.time.LocalDate;

public class Hotel extends Entity {
    private String hotelName;
    private String address;
    private String phoneNumber;
    private String email;

    public Hotel(int id, LocalDate createdDate, LocalDate updatedDate, String hotelName, String address, String phoneNumber, String email)
            throws HotelReservationDataException {
        super(id, createdDate, updatedDate);
        if (hotelName == null || hotelName.trim().isEmpty()) throw new HotelReservationDataException("Hotel name required");
        if (address == null || address.trim().isEmpty()) throw new HotelReservationDataException("Address required");
        if (!phoneNumber.matches("\\d{10}")) throw new HotelReservationDataException("Phone must be 10 digits");
        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$")) throw new HotelReservationDataException("Invalid email format");
        this.hotelName = hotelName;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public String getHotelName() { return hotelName; }
    public String getAddress() { return address; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getEmail() { return email; }
}
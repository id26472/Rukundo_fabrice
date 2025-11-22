package _26472.q4;

import java.time.LocalDate;

public class Room extends Hotel {
    private String roomNumber;
    private String roomType;
    private double pricePerNight;

    public Room(int id, LocalDate createdDate, LocalDate updatedDate,
                String hotelName, String address, String phoneNumber, String email,
                String roomNumber, String roomType, double pricePerNight)
            throws HotelReservationDataException {
        super(id, createdDate, updatedDate, hotelName, address, phoneNumber, email);
        if (roomNumber == null || roomNumber.trim().isEmpty()) throw new HotelReservationDataException("Room number required");
        if (roomType == null || roomType.trim().isEmpty()) throw new HotelReservationDataException("Room type required");
        if (pricePerNight <= 0) throw new HotelReservationDataException("Price per night must be > 0");
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.pricePerNight = pricePerNight;
    }

    public String getRoomNumber() { return roomNumber; }
    public String getRoomType() { return roomType; }
    public double getPricePerNight() { return pricePerNight; }
}

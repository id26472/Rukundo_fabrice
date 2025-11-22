package _26472.q4;

import java.time.LocalDate;

public class Service extends Booking {
    private String serviceName;
    private double serviceCost;

    public Service(int id, LocalDate createdDate, LocalDate updatedDate,
                   String hotelName, String address, String phoneNumber, String email,
                   String roomNumber, String roomType, double pricePerNight,
                   String customerName, String customerEmail, String contactNumber,
                   LocalDate bookingDate, LocalDate checkInDate, LocalDate checkOutDate,
                   String serviceName, double serviceCost)
            throws HotelReservationDataException {
        super(id, createdDate, updatedDate, hotelName, address, phoneNumber, email,
                roomNumber, roomType, pricePerNight, customerName, customerEmail, contactNumber,
                bookingDate, checkInDate, checkOutDate);
        if (serviceName == null || serviceName.trim().isEmpty()) throw new HotelReservationDataException("Service name required");
        if (serviceCost <= 0) throw new HotelReservationDataException("Service cost must be > 0");
        this.serviceName = serviceName;
        this.serviceCost = serviceCost;
    }

    public String getServiceName() { return serviceName; }
    public double getServiceCost() { return serviceCost; }
}

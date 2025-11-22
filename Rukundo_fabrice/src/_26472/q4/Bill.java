package _26472.q4;

import java.time.LocalDate;

public class Bill extends Payment {
    private double roomCharge;
    private double serviceCharge;
    private double totalBill;

    public Bill(int id, LocalDate createdDate, LocalDate updatedDate,
                String hotelName, String address, String phoneNumber, String email,
                String roomNumber, String roomType, double pricePerNight,
                String customerName, String customerEmail, String contactNumber,
                LocalDate bookingDate, LocalDate checkInDate, LocalDate checkOutDate,
                String serviceName, double serviceCost,
                String paymentMethod, LocalDate paymentDate,
                double roomCharge, double serviceCharge, double totalBill)
            throws HotelReservationDataException {
        super(id, createdDate, updatedDate, hotelName, address, phoneNumber, email,
                roomNumber, roomType, pricePerNight, customerName, customerEmail, contactNumber,
                bookingDate, checkInDate, checkOutDate, serviceName, serviceCost,
                paymentMethod, paymentDate);
        if (roomCharge <= 0) throw new HotelReservationDataException("Room charge must be > 0");
        if (serviceCharge <= 0) throw new HotelReservationDataException("Service charge must be > 0");
        if (totalBill <= 0) throw new HotelReservationDataException("Total bill must be > 0");
        this.roomCharge = roomCharge;
        this.serviceCharge = serviceCharge;
        this.totalBill = totalBill;
    }

    public double getRoomCharge() { return roomCharge; }
    public double getServiceCharge() { return serviceCharge; }
    public double getTotalBill() { return totalBill; }
}
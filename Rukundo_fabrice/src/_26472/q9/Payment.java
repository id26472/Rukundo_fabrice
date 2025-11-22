package _26472.q9;

import java.time.LocalDate;

public class Payment extends Baggage {
    private LocalDate paymentDate;
    private String paymentMode;

    public Payment(int id, LocalDate createdDate, LocalDate updatedDate,
                   String airlineName, String address, String contactEmail,
                   String flightNumber, String destination, String departureTime,
                   String passengerName, String passportNumber, String nationality,
                   String seatNumber, String seatType,
                   String ticketNumber, double price,
                   double baggageWeight, double baggageFee,
                   LocalDate paymentDate, String paymentMode)
            throws AirlineDataException {
        super(id, createdDate, updatedDate, airlineName, address, contactEmail,
                flightNumber, destination, departureTime, passengerName, passportNumber, nationality,
                seatNumber, seatType, ticketNumber, price,
                baggageWeight, baggageFee);
        if (paymentDate == null) throw new AirlineDataException("Payment date required");
        if (paymentMode == null || paymentMode.trim().isEmpty()) throw new AirlineDataException("Payment mode required");
        this.paymentDate = paymentDate;
        this.paymentMode = paymentMode;
    }

    public LocalDate getPaymentDate() { return paymentDate; }
    public String getPaymentMode() { return paymentMode; }
}
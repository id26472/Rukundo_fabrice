package _26472.q9;

import java.time.LocalDate;

public class Invoice extends Payment {
    private double totalFare;

    public Invoice(int id, LocalDate createdDate, LocalDate updatedDate,
                   String airlineName, String address, String contactEmail,
                   String flightNumber, String destination, String departureTime,
                   String passengerName, String passportNumber, String nationality,
                   String seatNumber, String seatType,
                   String ticketNumber, double price,
                   double baggageWeight, double baggageFee,
                   LocalDate paymentDate, String paymentMode,
                   double totalFare)
            throws AirlineDataException {
        super(id, createdDate, updatedDate, airlineName, address, contactEmail,
                flightNumber, destination, departureTime, passengerName, passportNumber, nationality,
                seatNumber, seatType, ticketNumber, price, baggageWeight, baggageFee,
                paymentDate, paymentMode);
        if (totalFare <= 0) throw new AirlineDataException("Total fare must be > 0");
        this.totalFare = totalFare;
    }

    public double getTotalFare() { return totalFare; }
}
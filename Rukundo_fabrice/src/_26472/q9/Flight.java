package _26472.q9;

import java.time.LocalDate;

public class Flight extends Airline {
    private String flightNumber;
    private String destination;
    private String departureTime;

    public Flight(int id, LocalDate createdDate, LocalDate updatedDate,
                  String airlineName, String address, String contactEmail,
                  String flightNumber, String destination, String departureTime)
            throws AirlineDataException {
        super(id, createdDate, updatedDate, airlineName, address, contactEmail);
        if (flightNumber == null || flightNumber.trim().isEmpty()) throw new AirlineDataException("Flight number required");
        if (destination == null || destination.trim().isEmpty()) throw new AirlineDataException("Destination required");
        if (departureTime == null || departureTime.trim().isEmpty()) throw new AirlineDataException("Departure time required");
        this.flightNumber = flightNumber;
        this.destination = destination;
        this.departureTime = departureTime;
    }

    public String getFlightNumber() { return flightNumber; }
    public String getDestination() { return destination; }
    public String getDepartureTime() { return departureTime; }
}
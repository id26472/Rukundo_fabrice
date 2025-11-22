package _26472.q9;

import java.time.LocalDate;
import java.util.Scanner;

public class AirlineMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String id = "26472";
        try {
            System.out.print(id + " Enter Entity ID: ");
            int entityId = Integer.parseInt(sc.nextLine());
            System.out.print(id + " Enter Created Date (YYYY-MM-DD): ");
            LocalDate createdDate = LocalDate.parse(sc.nextLine());
            System.out.print(id + " Enter Updated Date (YYYY-MM-DD): ");
            LocalDate updatedDate = LocalDate.parse(sc.nextLine());

            System.out.print(id + " Enter Airline Name: ");
            String airlineName = sc.nextLine();
            System.out.print(id + " Enter Address: ");
            String address = sc.nextLine();
            System.out.print(id + " Enter Airline Contact Email: ");
            String contactEmail = sc.nextLine();

            System.out.print(id + " Enter Flight Number: ");
            String flightNumber = sc.nextLine();
            System.out.print(id + " Enter Destination: ");
            String destination = sc.nextLine();
            System.out.print(id + " Enter Departure Time: ");
            String departureTime = sc.nextLine();

            System.out.print(id + " Enter Passenger Name: ");
            String passengerName = sc.nextLine();
            System.out.print(id + " Enter Passport Number: ");
            String passportNumber = sc.nextLine();
            System.out.print(id + " Enter Nationality: ");
            String nationality = sc.nextLine();

            System.out.print(id + " Enter Seat Number: ");
            String seatNumber = sc.nextLine();
            System.out.print(id + " Enter Seat Type (Economy/Business): ");
            String seatType = sc.nextLine();

            System.out.print(id + " Enter Ticket Number: ");
            String ticketNumber = sc.nextLine();
            System.out.print(id + " Enter Ticket Price: ");
            double price = Double.parseDouble(sc.nextLine());

            System.out.print(id + " Enter Baggage Weight: ");
            double baggageWeight = Double.parseDouble(sc.nextLine());
            System.out.print(id + " Enter Baggage Fee: ");
            double baggageFee = Double.parseDouble(sc.nextLine());

            System.out.print(id + " Enter Payment Date (YYYY-MM-DD): ");
            LocalDate paymentDate = LocalDate.parse(sc.nextLine());
            System.out.print(id + " Enter Payment Mode: ");
            String paymentMode = sc.nextLine();

            System.out.print(id + " Enter Total Fare: ");
            double totalFare = Double.parseDouble(sc.nextLine());

            TicketRecord record = new TicketRecord(
                    entityId, createdDate, updatedDate,
                    airlineName, address, contactEmail,
                    flightNumber, destination, departureTime,
                    passengerName, passportNumber, nationality,
                    seatNumber, seatType,
                    ticketNumber, price,
                    baggageWeight, baggageFee,
                    paymentDate, paymentMode,
                    totalFare
            );

            System.out.println(id + " --- Airline Ticketing System Record ---");
            System.out.println(id + " Airline: " + record.getAirlineName() + ", Address: " + record.getAddress() + ", Email: " + record.getContactEmail());
            System.out.println(id + " Flight: " + record.getFlightNumber() + " to " + record.getDestination() + ", Departs: " + record.getDepartureTime());
            System.out.println(id + " Passenger: " + record.getPassengerName() + ", Passport: " + record.getPassportNumber() + ", Nationality: " + record.getNationality());
            System.out.println(id + " Seat: " + record.getSeatNumber() + " (" + record.getSeatType() + ")");
            System.out.println(id + " Ticket: " + record.getTicketNumber() + ", Price: " + record.getPrice());
            System.out.println(id + " Baggage: Weight=" + record.getBaggageWeight() + ", Fee=" + record.getBaggageFee());
            System.out.println(id + " Payment: Date=" + record.getPaymentDate() + ", Mode=" + record.getPaymentMode());
            System.out.println(id + " Invoice: Total Fare=" + record.getTotalFare());
            System.out.printf(id + " Computed Invoice: %.2f\n", record.generateInvoice());

        } catch (AirlineDataException e) {
            System.err.println(id + " Error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println(id + " Unexpected Error: " + e.getMessage());
        }
        sc.close();
    }
}
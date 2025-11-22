package _26472.q5;


import java.time.LocalDate;

public class Payment extends Charge {
    private String paymentMode;
    private String transactionId;

    public Payment(int id, LocalDate createdDate, LocalDate updatedDate,
                   String companyName, String address, String phoneNumber,
                   String branchName, String locationCode,
                   String vehicleType, String registrationNumber, double dailyRate,
                   String customerName, String licenseNumber, String contactNumber,
                   LocalDate rentalDate, LocalDate returnDate, int rentalDays,
                   double rentalCharge, double penaltyCharge,
                   String paymentMode, String transactionId)
            throws VehicleRentalDataException {
        super(id, createdDate, updatedDate, companyName, address, phoneNumber, branchName, locationCode,
                vehicleType, registrationNumber, dailyRate, customerName, licenseNumber, contactNumber,
                rentalDate, returnDate, rentalDays, rentalCharge, penaltyCharge);
        if (paymentMode == null || paymentMode.trim().isEmpty()) throw new VehicleRentalDataException("Payment mode required");
        if (transactionId == null || transactionId.trim().isEmpty()) throw new VehicleRentalDataException("Transaction ID required");
        this.paymentMode = paymentMode;
        this.transactionId = transactionId;
    }

    public String getPaymentMode() { return paymentMode; }
    public String getTransactionId() { return transactionId; }
}
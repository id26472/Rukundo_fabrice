package _26472.q8;

import java.time.LocalDate;

public class Record extends Payment {
    private double totalFine;

    public Record(int id, LocalDate createdDate, LocalDate updatedDate,
                  String libraryName, String location, String phoneNumber,
                  String sectionName, String sectionCode,
                  String title, String author, String ISBN,
                  String memberName, int memberId, String contactNumber,
                  LocalDate borrowDate, LocalDate returnDate,
                  double fineAmount, int daysLate,
                  LocalDate paymentDate, String paymentMode,
                  double totalFine)
            throws LibraryDataException {
        super(id, createdDate, updatedDate, libraryName, location, phoneNumber, sectionName, sectionCode,
                title, author, ISBN, memberName, memberId, contactNumber,
                borrowDate, returnDate, fineAmount, daysLate, paymentDate, paymentMode);
        if (totalFine <= 0) throw new LibraryDataException("Total fine must be > 0");
        this.totalFine = totalFine;
    }

    public double getTotalFine() { return totalFine; }
}
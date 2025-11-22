package _26472.q8;

import java.time.LocalDate;

public final class LibraryRecord extends Record {
    public LibraryRecord(int id, LocalDate createdDate, LocalDate updatedDate,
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
                borrowDate, returnDate, fineAmount, daysLate, paymentDate, paymentMode, totalFine);
    }

    public double calculateFine() {
        return getFineAmount() * getDaysLate();
    }
}
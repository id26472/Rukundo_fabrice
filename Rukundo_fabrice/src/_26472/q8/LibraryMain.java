package _26472.q8;

import java.time.LocalDate;
import java.util.Scanner;

public class LibraryMain {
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

            System.out.print(id + " Enter Library Name: ");
            String libraryName = sc.nextLine();
            System.out.print(id + " Enter Location: ");
            String location = sc.nextLine();
            System.out.print(id + " Enter Library Phone (10 digits): ");
            String phone = sc.nextLine();

            System.out.print(id + " Enter Section Name: ");
            String sectionName = sc.nextLine();
            System.out.print(id + " Enter Section Code (≥3 chars): ");
            String sectionCode = sc.nextLine();

            System.out.print(id + " Enter Book Title: ");
            String title = sc.nextLine();
            System.out.print(id + " Enter Book Author: ");
            String author = sc.nextLine();
            System.out.print(id + " Enter Book ISBN (≥10 chars): ");
            String isbn = sc.nextLine();

            System.out.print(id + " Enter Member Name: ");
            String memberName = sc.nextLine();
            System.out.print(id + " Enter Member ID: ");
            int memberId = Integer.parseInt(sc.nextLine());
            System.out.print(id + " Enter Member Contact (10 digits): ");
            String memberContact = sc.nextLine();

            System.out.print(id + " Enter Borrow Date (YYYY-MM-DD): ");
            LocalDate borrowDate = LocalDate.parse(sc.nextLine());
            System.out.print(id + " Enter Return Date (YYYY-MM-DD): ");
            LocalDate returnDate = LocalDate.parse(sc.nextLine());

            System.out.print(id + " Enter Fine Amount per Day: ");
            double fineAmount = Double.parseDouble(sc.nextLine());
            System.out.print(id + " Enter Number of Days Late: ");
            int daysLate = Integer.parseInt(sc.nextLine());

            System.out.print(id + " Enter Payment Date (YYYY-MM-DD): ");
            LocalDate paymentDate = LocalDate.parse(sc.nextLine());
            System.out.print(id + " Enter Payment Mode: ");
            String paymentMode = sc.nextLine();

            System.out.print(id + " Enter Total Fine: ");
            double totalFine = Double.parseDouble(sc.nextLine());

            LibraryRecord record = new LibraryRecord(
                    entityId, createdDate, updatedDate,
                    libraryName, location, phone,
                    sectionName, sectionCode,
                    title, author, isbn,
                    memberName, memberId, memberContact,
                    borrowDate, returnDate, fineAmount, daysLate,
                    paymentDate, paymentMode, totalFine
            );

            System.out.println(id + " --- Library Management System Record ---");
            System.out.println(id + " Library: " + record.getLibraryName() + ", Location: " + record.getLocation());
            System.out.println(id + " Section: " + record.getSectionName() + " (" + record.getSectionCode() + ")");
            System.out.println(id + " Book: " + record.getTitle() + " by " + record.getAuthor() + ", ISBN: " + record.getISBN());
            System.out.println(id + " Member: " + record.getMemberName() + " (ID: " + record.getMemberId() + "), Contact: " + record.getContactNumber());
            System.out.println(id + " Borrow Date: " + record.getBorrowDate() + ", Return Date: " + record.getReturnDate());
            System.out.println(id + " Fine Amount Per Day: " + record.getFineAmount() + ", Days Late: " + record.getDaysLate());
            System.out.println(id + " Payment: " + record.getPaymentDate() + ", Mode: " + record.getPaymentMode());
            System.out.println(id + " Total Fine: " + record.getTotalFine());
            System.out.printf(id + " Computed Fine: %.2f\n", record.calculateFine());

        } catch (LibraryDataException e) {
            System.err.println(id + " Error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println(id + " Unexpected Error: " + e.getMessage());
        }
        sc.close();
    }
}
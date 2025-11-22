package _26472.q6;

import java.time.LocalDate;
import java.util.Scanner;

public class BankMain {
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

            System.out.print(id + " Enter Bank Name: ");
            String bankName = sc.nextLine();
            System.out.print(id + " Enter Branch Code (≥3 chars): ");
            String branchCode = sc.nextLine();
            System.out.print(id + " Enter Address: ");
            String address = sc.nextLine();

            System.out.print(id + " Enter Account Number: ");
            String accountNumber = sc.nextLine();
            System.out.print(id + " Enter Account Type: ");
            String accountType = sc.nextLine();
            System.out.print(id + " Enter Balance: ");
            double balance = Double.parseDouble(sc.nextLine());

            System.out.print(id + " Enter Customer Name: ");
            String customerName = sc.nextLine();
            System.out.print(id + " Enter Customer Email: ");
            String email = sc.nextLine();
            System.out.print(id + " Enter Customer Phone (10 digits): ");
            String phone = sc.nextLine();

            System.out.print(id + " Enter Transaction ID: ");
            String transactionId = sc.nextLine();
            System.out.print(id + " Enter Transaction Type: ");
            String transactionType = sc.nextLine();
            System.out.print(id + " Enter Transaction Amount: ");
            double amount = Double.parseDouble(sc.nextLine());

            System.out.print(id + " Enter Deposit Amount: ");
            double depositAmount = Double.parseDouble(sc.nextLine());
            System.out.print(id + " Enter Deposit Date (YYYY-MM-DD): ");
            LocalDate depositDate = LocalDate.parse(sc.nextLine());

            System.out.print(id + " Enter Withdrawal Amount: ");
            double withdrawalAmount = Double.parseDouble(sc.nextLine());
            System.out.print(id + " Enter Withdrawal Date (YYYY-MM-DD): ");
            LocalDate withdrawalDate = LocalDate.parse(sc.nextLine());

            System.out.print(id + " Enter Loan Amount: ");
            double loanAmount = Double.parseDouble(sc.nextLine());
            System.out.print(id + " Enter Interest Rate: ");
            double interestRate = Double.parseDouble(sc.nextLine());
            System.out.print(id + " Enter Loan Duration: ");
            int duration = Integer.parseInt(sc.nextLine());

            System.out.print(id + " Enter Payment Amount: ");
            double paymentAmount = Double.parseDouble(sc.nextLine());
            System.out.print(id + " Enter Payment Date (YYYY-MM-DD): ");
            LocalDate paymentDate = LocalDate.parse(sc.nextLine());

            AccountRecord record = new AccountRecord(
                    entityId, createdDate, updatedDate,
                    bankName, branchCode, address,
                    accountNumber, accountType, balance,
                    customerName, email, phone,
                    transactionId, transactionType, amount,
                    depositAmount, depositDate,
                    withdrawalAmount, withdrawalDate,
                    loanAmount, interestRate, duration,
                    paymentAmount, paymentDate
            );

            System.out.println(id + " --- Banking System Record ---");
            System.out.println(id + " Bank: " + record.getBankName() + " | Branch: " + record.getBranchCode() + " | Address: " + record.getAddress());
            System.out.println(id + " Account: " + record.getAccountNumber() + " (" + record.getAccountType() + "), Balance: " + record.getBalance());
            System.out.println(id + " Customer: " + record.getCustomerName() + ", Email: " + record.getEmail() + ", Phone: " + record.getPhoneNumber());
            System.out.println(id + " Transaction: " + record.getTransactionId() + " (" + record.getTransactionType() + "), Amount: " + record.getAmount());
            System.out.println(id + " Deposit: " + record.getDepositAmount() + ", Date: " + record.getDepositDate());
            System.out.println(id + " Withdrawal: " + record.getWithdrawalAmount() + ", Date: " + record.getWithdrawalDate());
            System.out.println(id + " Loan: " + record.getLoanAmount() + " @ " + record.getInterestRate() + "%, Duration: " + record.getDuration());
            System.out.println(id + " Payment: " + record.getPaymentAmount() + ", Date: " + record.getPaymentDate());
            System.out.printf(id + " Computed Loan Interest: %.2f\n", record.calculateInterest());

        } catch (BankingDataException e) {
            System.err.println(id + " Error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println(id + " Unexpected Error: " + e.getMessage());
        }
        sc.close();
    }
}
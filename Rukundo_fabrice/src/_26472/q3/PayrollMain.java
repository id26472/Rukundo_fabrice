package _26472.q3;

import java.time.LocalDate;
import java.util.Scanner;

public class PayrollMain {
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

            System.out.print(id + " Enter Company Name: ");
            String companyName = sc.nextLine();
            System.out.print(id + " Enter Company Address: ");
            String address = sc.nextLine();
            System.out.print(id + " Enter Company Phone (10 digits): ");
            String phone = sc.nextLine();
            System.out.print(id + " Enter Company Email: ");
            String email = sc.nextLine();

            System.out.print(id + " Enter Department Name: ");
            String departmentName = sc.nextLine();
            System.out.print(id + " Enter Department Code: ");
            String departmentCode = sc.nextLine();

            System.out.print(id + " Enter Manager Name: ");
            String managerName = sc.nextLine();
            System.out.print(id + " Enter Manager Email: ");
            String managerEmail = sc.nextLine();
            System.out.print(id + " Enter Manager Phone (10 digits): ");
            String managerPhone = sc.nextLine();

            System.out.print(id + " Enter Employee Name: ");
            String employeeName = sc.nextLine();
            System.out.print(id + " Enter Employee ID: ");
            int employeeId = Integer.parseInt(sc.nextLine());
            System.out.print(id + " Enter Employee Designation: ");
            String designation = sc.nextLine();
            System.out.print(id + " Enter Employee Contact (10 digits): ");
            String employeeContact = sc.nextLine();

            System.out.print(id + " Enter Total Days: ");
            int totalDays = Integer.parseInt(sc.nextLine());
            System.out.print(id + " Enter Present Days: ");
            int presentDays = Integer.parseInt(sc.nextLine());
            System.out.print(id + " Enter Leave Days: ");
            int leaveDays = Integer.parseInt(sc.nextLine());

            System.out.print(id + " Enter Housing Allowance: ");
            double housingAllowance = Double.parseDouble(sc.nextLine());
            System.out.print(id + " Enter Transport Allowance: ");
            double transportAllowance = Double.parseDouble(sc.nextLine());

            System.out.print(id + " Enter Tax Deduction: ");
            double taxDeduction = Double.parseDouble(sc.nextLine());
            System.out.print(id + " Enter Loan Deduction: ");
            double loanDeduction = Double.parseDouble(sc.nextLine());

            System.out.print(id + " Enter Basic Salary: ");
            double basicSalary = Double.parseDouble(sc.nextLine());
            System.out.print(id + " Enter Gross Salary: ");
            double grossSalary = Double.parseDouble(sc.nextLine());
            System.out.print(id + " Enter Net Salary: ");
            double netSalary = Double.parseDouble(sc.nextLine());

            PayrollRecord record = new PayrollRecord(
                    entityId, createdDate, updatedDate,
                    companyName, address, phone, email,
                    departmentName, departmentCode,
                    managerName, managerEmail, managerPhone,
                    employeeName, employeeId, designation, employeeContact,
                    totalDays, presentDays, leaveDays,
                    housingAllowance, transportAllowance,
                    taxDeduction, loanDeduction,
                    basicSalary, grossSalary, netSalary
            );

            System.out.println(id + " --- Employee Payroll System Record ---");
            System.out.println(id + " Company: " + record.getCompanyName() + ", Address: " + record.getAddress());
            System.out.println(id + " Phone: " + record.getPhoneNumber() + ", Email: " + record.getEmail());
            System.out.println(id + " Department: " + record.getDepartmentName() + " (" + record.getDepartmentCode() + ")");
            System.out.println(id + " Manager: " + record.getManagerName() + ", Email: " + record.getManagerEmail() +
                    ", Phone: " + record.getPhone());
            System.out.println(id + " Employee: " + record.getEmployeeName() + " (ID#" + record.getEmployeeId() + "), " +
                    "Designation: " + record.getDesignation() + ", Contact: " + record.getContactNumber());
            System.out.println(id + " Attendance: Total=" + record.getTotalDays() + ", Present=" + record.getPresentDays() +
                    ", Leave=" + record.getLeaveDays());
            System.out.println(id + " Allowances: Housing=" + record.getHousingAllowance() +
                    ", Transport=" + record.getTransportAllowance());
            System.out.println(id + " Deductions: Tax=" + record.getTaxDeduction() +
                    ", Loan=" + record.getLoanDeduction());
            System.out.println(id + " Salary: Basic=" + record.getBasicSalary() +
                    ", Gross=" + record.getGrossSalary() + ", Net=" + record.getNetSalary());
            System.out.printf(id + " Computed Net Salary: %.2f\n", record.calculateNetSalary());

        } catch (PayrollDataException e) {
            System.err.println(id + " Error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println(id + " Unexpected Error: " + e.getMessage());
        }
        sc.close();
    }
}
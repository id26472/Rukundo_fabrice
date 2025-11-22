package _26472.q1;

import java.time.LocalDate;
import java.util.Scanner;

public class HospitalMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String id = "26472"; // Output prefix

        try {
            System.out.print(id + " Enter Entity ID: ");
            int entityId = sc.nextInt();
            sc.nextLine();
            System.out.print(id + " Enter Created Date (YYYY-MM-DD): ");
            LocalDate createdDate = LocalDate.parse(sc.nextLine());
            System.out.print(id + " Enter Updated Date (YYYY-MM-DD): ");
            LocalDate updatedDate = LocalDate.parse(sc.nextLine());

            System.out.print(id + " Enter Hospital Name: ");
            String hospitalName = sc.nextLine();
            System.out.print(id + " Enter Address: ");
            String hAddress = sc.nextLine();
            System.out.print(id + " Enter Hospital Phone (10 digits): ");
            String hPhone = sc.nextLine();
            System.out.print(id + " Enter Hospital Email: ");
            String hEmail = sc.nextLine();

            System.out.print(id + " Enter Department Name: ");
            String deptName = sc.nextLine();
            System.out.print(id + " Enter Department Code: ");
            String deptCode = sc.nextLine();

            System.out.print(id + " Enter Doctor Name: ");
            String doctorName = sc.nextLine();
            System.out.print(id + " Enter Doctor Specialization: ");
            String specialization = sc.nextLine();
            System.out.print(id + " Enter Doctor Email: ");
            String doctorEmail = sc.nextLine();
            System.out.print(id + " Enter Doctor Phone: ");
            String doctorPhone = sc.nextLine();

            System.out.print(id + " Enter Nurse Name: ");
            String nurseName = sc.nextLine();
            System.out.print(id + " Enter Shift (Day/Night): ");
            String shift = sc.nextLine();
            System.out.print(id + " Enter Years of Experience: ");
            int yearsOfExperience = Integer.parseInt(sc.nextLine());

            System.out.print(id + " Enter Patient Name: ");
            String patientName = sc.nextLine();
            System.out.print(id + " Enter Age: ");
            int age = Integer.parseInt(sc.nextLine());
            System.out.print(id + " Enter Gender (Male/Female/Other): ");
            String gender = sc.nextLine();
            System.out.print(id + " Enter Patient Contact (10 digits): ");
            String patientContact = sc.nextLine();

            System.out.print(id + " Enter Admission Date (YYYY-MM-DD): ");
            LocalDate admissionDate = LocalDate.parse(sc.nextLine());
            System.out.print(id + " Enter Room Number: ");
            String roomNumber = sc.nextLine();
            System.out.print(id + " Enter Room Charges: ");
            double roomCharges = Double.parseDouble(sc.nextLine());

            System.out.print(id + " Enter Diagnosis: ");
            String diagnosis = sc.nextLine();
            System.out.print(id + " Enter Treatment Given: ");
            String treatmentGiven = sc.nextLine();
            System.out.print(id + " Enter Treatment Cost: ");
            double treatmentCost = Double.parseDouble(sc.nextLine());

            System.out.print(id + " Enter Doctor Fee: ");
            double doctorFee = Double.parseDouble(sc.nextLine());
            System.out.print(id + " Enter Medicine Cost: ");
            double medicineCost = Double.parseDouble(sc.nextLine());
            System.out.print(id + " Enter Total Bill: ");
            double totalBill = Double.parseDouble(sc.nextLine());

            HospitalRecord record = new HospitalRecord(
                    entityId, createdDate, updatedDate,
                    hospitalName, hAddress, hPhone, hEmail,
                    deptName, deptCode,
                    doctorName, specialization, doctorEmail, doctorPhone,
                    nurseName, shift, yearsOfExperience,
                    patientName, age, gender, patientContact,
                    admissionDate, roomNumber, roomCharges,
                    diagnosis, treatmentGiven, treatmentCost,
                    doctorFee, medicineCost, totalBill
            );

            // Output
            System.out.println(id + " --- Hospital Management System Record ---");
            System.out.println(id + " Hospital: " + record.getHospitalName() + ", Address: " + record.getAddress());
            System.out.println(id + " Phone: " + record.getPhoneNumber() + ", Email: " + record.getEmail());
            System.out.println(id + " Department: " + record.getDepartmentName() + ", Code: " + record.getDepartmentCode());
            System.out.println(id + " Doctor: " + record.getDoctorName() + " (" + record.getSpecialization() + "), Email: " + record.getDoctorEmail());
            System.out.println(id + " Nurse: " + record.getNurseName() + ", Shift: " + record.getShift() + ", Exp: " + record.getYearsOfExperience());
            System.out.println(id + " Patient: " + record.getPatientName() + ", Age: " + record.getAge()
                    + ", Gender: " + record.getGender() + ", Contact: " + record.getContactNumber());
            System.out.println(id + " Admission Date: " + record.getAdmissionDate() + ", Room: " + record.getRoomNumber() + ", Room Charges: " + record.getRoomCharges());
            System.out.println(id + " Diagnosis: " + record.getDiagnosis() + ", Treatment: " + record.getTreatmentGiven() + ", Cost: " + record.getTreatmentCost());
            System.out.println(id + " Doctor Fee: " + record.getDoctorFee() + ", Medicine Cost: " + record.getMedicineCost());
            System.out.printf(id + " Final Computed Bill: %.2f\n", record.generateBill());

        } catch (HospitalDataException e) {
            System.err.println(id + " Error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println(id + " Unexpected Error: " + e.getMessage());
        }
        sc.close();
    }
}

package _26472.q1;

import java.time.LocalDate;

public class Bill extends Treatment {
    private double doctorFee;
    private double medicineCost;
    private double totalBill;

    public Bill(int id, LocalDate createDate, LocalDate updateDate, String hospitalName, String address, String phoneNumber, String email, String departmentName, String departmentCode, String doctorName, String specialization, String doctorEmail, String phone, String nurseName, String shift, int yearsOfExperience, String patientName, int age, String gender, String contactNumber, LocalDate admissionDate, String roomNumber, double roomCharges, String diagnosis, String treatmentGiven, double treatmentCost, double doctorFee, double medicineCost, double totalBill) throws HospitalDataException {
        super(id, createDate, updateDate, hospitalName, address, phoneNumber, email, departmentName, departmentCode, doctorName, specialization, doctorEmail, phone, nurseName, shift, yearsOfExperience, patientName, age, gender, contactNumber, admissionDate, roomNumber, roomCharges, diagnosis, treatmentGiven, treatmentCost);
        if (doctorFee < 0.0) {
            throw new HospitalDataException("Doctor fee can't be negative");
        } else if (medicineCost < 0.0) {
            throw new HospitalDataException("Medicine cost must be positive");
        } else if (totalBill < 0.0) {
            throw new HospitalDataException("Total bill must be > 0");
        } else {
            this.doctorFee = doctorFee;
            this.medicineCost = medicineCost;
            this.totalBill = totalBill;
        }
    }

    public double getDoctorFee() {
        return this.doctorFee;
    }

    public double getMedicineCost() {
        return this.medicineCost;
    }

    public double getTotalBill() {
        return this.totalBill;
    }
}

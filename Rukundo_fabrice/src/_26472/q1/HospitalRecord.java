package _26472.q1;

import java.time.LocalDate;

public class HospitalRecord extends Bill {
    public HospitalRecord(int id, LocalDate createDate, LocalDate updateDate, String hospitalName, String address, String phoneNumber, String email, String departmentName, String departmentCode, String doctorName, String specialization, String doctorEmail, String phone, String nurseName, String shift, int yearsOfExperience, String patientName, int age, String gender, String contactNumber, LocalDate admissionDate, String roomNumber, double roomCharges, String diagnosis, String treatmentGiven, double treatmentCost, double doctorFee, double medicineCost, double totalBill) throws HospitalDataException {
        super(id, createDate, updateDate, hospitalName, address, phoneNumber, email, departmentName, departmentCode, doctorName, specialization, doctorEmail, phone, nurseName, shift, yearsOfExperience, patientName, age, gender, contactNumber, admissionDate, roomNumber, roomCharges, diagnosis, treatmentGiven, treatmentCost, doctorFee, medicineCost, totalBill);
    }

    public double generateBill() {
        return this.getRoomCharges() + this.getTreatmentCost() + this.getDoctorFee() + this.getMedicineCost();
    }
}
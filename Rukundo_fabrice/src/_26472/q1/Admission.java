package _26472.q1;

import java.time.LocalDate;

public class Admission extends Patient {
    private LocalDate admissionDate;
    private String roomNumber;
    private double roomCharges;

    public Admission(int id, LocalDate createDate, LocalDate updateDate, String hospitalName, String address, String phoneNumber, String email, String departmentName, String departmentCode, String doctorName, String specialization, String doctorEmail, String phone, String nurseName, String shift, int yearsOfExperience, String patientName, int age, String gender, String contactNumber, LocalDate admissionDate, String roomNumber, double roomCharges) throws HospitalDataException {
        super(id, createDate, updateDate, hospitalName, address, phoneNumber, email, departmentName, departmentCode, doctorName, specialization, doctorEmail, phone, nurseName, shift, yearsOfExperience, patientName, age, gender, contactNumber);
        if (admissionDate == null) {
            throw new HospitalDataException("Admission Date is required");
        } else if (roomNumber != null && !roomNumber.trim().isEmpty()) {
            if (roomCharges < 0.0) {
                throw new HospitalDataException("Room Charges must be grater than zero");
            } else {
                this.admissionDate = admissionDate;
                this.roomNumber = roomNumber;
                this.roomCharges = roomCharges;
            }
        } else {
            throw new HospitalDataException("Room Number is required");
        }
    }

    public LocalDate getAdmissionDate() {
        return this.admissionDate;
    }

    public String getRoomNumber() {
        return this.roomNumber;
    }

    public double getRoomCharges() {
        return this.roomCharges;
    }
}

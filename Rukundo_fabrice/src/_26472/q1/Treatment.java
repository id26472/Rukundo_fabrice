package _26472.q1;

import java.time.LocalDate;

public class Treatment extends Admission {
    private String diagnosis;
    private String treatmentGiven;
    private double treatmentCost;

    public Treatment(int id, LocalDate createDate, LocalDate updateDate, String hospitalName, String address, String phoneNumber, String email, String departmentName, String departmentCode, String doctorName, String specialization, String doctorEmail, String phone, String nurseName, String shift, int yearsOfExperience, String patientName, int age, String gender, String contactNumber, LocalDate admissionDate, String roomNumber, double roomCharges, String diagnosis, String treatmentGiven, double treatmentCost) throws HospitalDataException {
        super(id, createDate, updateDate, hospitalName, address, phoneNumber, email, departmentName, departmentCode, doctorName, specialization, doctorEmail, phone, nurseName, shift, yearsOfExperience, patientName, age, gender, contactNumber, admissionDate, roomNumber, roomCharges);
        if (diagnosis != null && !diagnosis.trim().isEmpty()) {
            if (treatmentGiven != null && !treatmentGiven.trim().isEmpty()) {
                if (treatmentCost <= 0.0) {
                    throw new HospitalDataException("Treatment cost must be positive");
                } else {
                    this.diagnosis = diagnosis;
                    this.treatmentGiven = treatmentGiven;
                    this.treatmentCost = treatmentCost;
                }
            } else {
                throw new HospitalDataException("Treatment given required");
            }
        } else {
            throw new HospitalDataException("Diagnosis required");
        }
    }

    public String getDiagnosis() {
        return this.diagnosis;
    }

    public String getTreatmentGiven() {
        return this.treatmentGiven;
    }

    public double getTreatmentCost() {
        return this.treatmentCost;
    }
}


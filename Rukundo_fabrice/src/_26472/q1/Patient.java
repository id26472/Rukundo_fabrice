package _26472.q1;

import java.time.LocalDate;

public class Patient extends Nurse {
    private String patientName;
    private int age;
    private String gender;
    private String contactNumber;

    public Patient(int id, LocalDate createDate, LocalDate updateDate, String hospitalName, String address, String phoneNumber, String email, String departmentName, String departmentCode, String doctorName, String specialization, String doctorEmail, String phone, String nurseName, String shift, int yearsOfExperience, String patientName, int age, String gender, String contactNumber) throws HospitalDataException {
        super(id, createDate, updateDate, hospitalName, address, phoneNumber, email, departmentName, departmentCode, doctorName, specialization, doctorEmail, phone, nurseName, shift, yearsOfExperience);
        if (patientName != null && !patientName.trim().isEmpty()) {
            if (age <= 0) {
                throw new HospitalDataException("Age must be above Zero");
            } else if (!gender.equals("Male") && !gender.equals("Female") && !gender.equals("other")) {
                throw new HospitalDataException("Gender must be 'Male' or 'Female' or 'other'");
            } else if (!contactNumber.matches("\\d{10}")) {
                throw new HospitalDataException("Contact number must be a valid number");
            } else {
                this.patientName = patientName;
                this.age = age;
                this.gender = gender;
                this.contactNumber = contactNumber;
            }
        } else {
            throw new HospitalDataException("You have to enter Patient name");
        }
    }

    public String getPatientName() {
        return this.patientName;
    }

    public int getAge() {
        return this.age;
    }

    public String getGender() {
        return this.gender;
    }

    public String getContactNumber() {
        return this.contactNumber;
    }
}

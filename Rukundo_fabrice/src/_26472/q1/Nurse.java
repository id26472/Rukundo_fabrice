package _26472.q1;

import java.time.LocalDate;

public class Nurse extends Doctor {
    private String nurseName;
    private String shift;
    private int yearsOfExperience;

    public Nurse(int id, LocalDate createDate, LocalDate updateDate, String hospitalName, String address, String phoneNumber, String email, String departmentName, String departmentCode, String doctorName, String specialization, String doctorEmail, String phone, String nurseName, String shift, int yearsOfExperience) throws HospitalDataException {
        super(id, createDate, updateDate, hospitalName, address, phoneNumber, email, departmentName, departmentCode, doctorName, specialization, doctorEmail, phone);
        if (nurseName != null && !nurseName.trim().isEmpty()) {
            if (!shift.equals("Day") && !shift.equals("Night")) {
                throw new HospitalDataException("Shift must be 'Day' or 'Night'");
            } else if (yearsOfExperience < 0) {
                throw new HospitalDataException("Years of experience must be grater than or equal to zero");
            } else {
                this.nurseName = nurseName;
                this.shift = shift;
                this.yearsOfExperience = yearsOfExperience;
            }
        } else {
            throw new HospitalDataException("Nurse name is required");
        }
    }

    public String getNurseName() {
        return this.nurseName;
    }

    public String getShift() {
        return this.shift;
    }

    public int getYearsOfExperience() {
        return this.yearsOfExperience;
    }
}

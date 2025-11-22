package _26472.q1;

import java.time.LocalDate;

public class Doctor extends Department {
    private String doctorName;
    private String specialization;
    private String doctorEmail;
    private String phone;

    public Doctor(int id, LocalDate createDate, LocalDate updateDate, String hospitalName, String address, String phoneNumber, String email, String departmentName, String departmentCode, String doctorName, String specialization, String doctorEmail, String phone) throws HospitalDataException {
        super(id, createDate, updateDate, hospitalName, address, phoneNumber, email, departmentName, departmentCode);
        if (doctorName != null && !doctorName.trim().isEmpty()) {
            if (specialization != null && !specialization.trim().isEmpty()) {
                if (!doctorEmail.matches("^[\\w.-]+@[\\w.-]+\\.\\w.{2,}$")) {
                    throw new HospitalDataException("Doctor email required");
                } else if (!phone.matches("\\d{10}")) {
                    throw new HospitalDataException("Phone Number must be 10 digits");
                } else {
                    this.doctorName = doctorName;
                    this.specialization = specialization;
                    this.doctorEmail = doctorEmail;
                    this.phone = phone;
                }
            } else {
                throw new HospitalDataException("Specialization must not be null or empty");
            }
        } else {
            throw new HospitalDataException("Doctor name required");
        }
    }

    public String getDoctorName() {
        return this.doctorName;
    }

    public String getSpecialization() {
        return this.specialization;
    }

    public String getDoctorEmail() {
        return this.doctorEmail;
    }

    public String getPhone() {
        return this.phone;
    }
}


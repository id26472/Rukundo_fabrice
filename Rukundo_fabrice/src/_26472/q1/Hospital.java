package _26472.q1;

import java.time.LocalDate;

public class Hospital extends Entity {
    private String hospitalName;
    private String address;
    private String phoneNumber;
    private String email;

    public Hospital(int id, LocalDate createDate, LocalDate updateDate, String hospitalName, String address, String phoneNumber, String email) throws HospitalDataException {
        super(id, createDate, updateDate);
        if (hospitalName != null && !hospitalName.trim().isEmpty()) {
            if (address != null && !address.trim().isEmpty()) {
                if (!phoneNumber.matches("\\d{10}")) {
                    throw new HospitalDataException("Phone number must be 10 digits");
                } else if (!email.matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$")) {
                    throw new HospitalDataException("Invalid email format");
                } else {
                    this.hospitalName = hospitalName;
                    this.address = address;
                    this.phoneNumber = phoneNumber;
                    this.email = email;
                }
            } else {
                throw new HospitalDataException("Address required");
            }
        } else {
            throw new HospitalDataException("Hospital name is required");
        }
    }

    public String getHospitalName() {
        return this.hospitalName;
    }

    public String getAddress() {
        return this.address;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public String getEmail() {
        return this.email;
    }
}

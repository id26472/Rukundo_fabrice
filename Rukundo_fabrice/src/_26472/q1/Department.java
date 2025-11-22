package _26472.q1;

import java.time.LocalDate;

public class Department extends Hospital {
    private String departmentName;
    private String departmentCode;

    public Department(int id, LocalDate createDate, LocalDate updateDate, String hospitalName, String address, String phoneNumber, String email, String departmentName, String departmentCode) throws HospitalDataException {
        super(id, createDate, updateDate, hospitalName, address, phoneNumber, email);
        if (departmentName != null && !departmentName.trim().isEmpty()) {
            if (!departmentCode.matches("[A-Za-z0-9]{9,}")) {
                throw new HospitalDataException("Department code must be alphanumeric >=3 chars");
            } else {
                this.departmentName = departmentName;
                this.departmentCode = departmentCode;
            }
        } else {
            throw new HospitalDataException("Department name required");
        }
    }

    public String getDepartmentName() {
        return this.departmentName;
    }

    public String getDepartmentCode() {
        return this.departmentCode;
    }
}

package _26472.q3;

import java.time.LocalDate;

public class Manager extends Department {
    private String managerName;
    private String managerEmail;
    private String phone;

    public Manager(int id, LocalDate createdDate, LocalDate updatedDate,
                   String companyName, String address, String phoneNumber, String email,
                   String departmentName, String departmentCode,
                   String managerName, String managerEmail, String phone)
            throws PayrollDataException {
        super(id, createdDate, updatedDate, companyName, address, phoneNumber, email,
                departmentName, departmentCode);
        if (managerName == null || managerName.trim().isEmpty()) throw new PayrollDataException("Manager name required");
        if (!managerEmail.matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$")) throw new PayrollDataException("Manager email invalid");
        if (!phone.matches("\\d{10}")) throw new PayrollDataException("Manager phone must be 10 digits");
        this.managerName = managerName;
        this.managerEmail = managerEmail;
        this.phone = phone;
    }

    public String getManagerName() { return managerName; }
    public String getManagerEmail() { return managerEmail; }
    public String getPhone() { return phone; }
}

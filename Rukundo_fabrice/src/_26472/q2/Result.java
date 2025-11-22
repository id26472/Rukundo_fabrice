package _26472.q2;

import java.time.LocalDate;

public class Result extends Exam {
    private int obtainedMarks;
    private String remarks;

    public Result(int id, LocalDate createdDate, LocalDate updatedDate,
                  String schoolName, String address, String phoneNumber, String email,
                  String departmentName, String departmentCode,
                  String teacherName, String subject, String teacherEmail, String teacherPhone,
                  String studentName, int rollNumber, String grade, String studentContact,
                  String courseName, String courseCode, int creditHours,
                  String examName, int maxMarks, LocalDate examDate,
                  int obtainedMarks, String remarks)
            throws SchoolDataException {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email,
                departmentName, departmentCode, teacherName, subject, teacherEmail, teacherPhone,
                studentName, rollNumber, grade, studentContact, courseName, courseCode, creditHours,
                examName, maxMarks, examDate);
        if (obtainedMarks < 0) throw new SchoolDataException("Obtained marks must be ≥ 0");
        if (remarks == null || remarks.trim().isEmpty()) throw new SchoolDataException("Remarks required");
        this.obtainedMarks = obtainedMarks;
        this.remarks = remarks;
    }

    public int getObtainedMarks() { return obtainedMarks; }
    public String getRemarks() { return remarks; }
}
package _26472.q2;

import java.time.LocalDate;

public final class StudentRecord extends Fee {

    public StudentRecord(int id, LocalDate createdDate, LocalDate updatedDate,
                         String schoolName, String address, String phoneNumber, String email,
                         String departmentName, String departmentCode,
                         String teacherName, String subject, String teacherEmail, String teacherPhone,
                         String studentName, int rollNumber, String grade, String studentContact,
                         String courseName, String courseCode, int creditHours,
                         String examName, int maxMarks, LocalDate examDate,
                         int obtainedMarks, String remarks,
                         double tuitionFee, double examFee, double totalFee)
            throws SchoolDataException {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email,
                departmentName, departmentCode, teacherName, subject, teacherEmail, teacherPhone,
                studentName, rollNumber, grade, studentContact, courseName, courseCode, creditHours,
                examName, maxMarks, examDate, obtainedMarks, remarks, tuitionFee, examFee, totalFee);
    }

    public double calculateAverageMarks() {
        return (getMaxMarks() > 0)
                ? ((getObtainedMarks() * 100.0) / getMaxMarks())
                : 0;
    }
}

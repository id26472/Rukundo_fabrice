package _26472.q2;

import java.time.LocalDate;

public class Fee extends Result {
    private double tuitionFee;
    private double examFee;
    private double totalFee;

    public Fee(int id, LocalDate createdDate, LocalDate updatedDate,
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
                examName, maxMarks, examDate, obtainedMarks, remarks);
        if (tuitionFee <= 0) throw new SchoolDataException("Tuition fee must be > 0");
        if (examFee <= 0) throw new SchoolDataException("Exam fee must be > 0");
        if (totalFee <= 0) throw new SchoolDataException("Total fee must be > 0");
        this.tuitionFee = tuitionFee;
        this.examFee = examFee;
        this.totalFee = totalFee;
    }

    public double getTuitionFee() { return tuitionFee; }
    public double getExamFee() { return examFee; }
    public double getTotalFee() { return totalFee; }
}
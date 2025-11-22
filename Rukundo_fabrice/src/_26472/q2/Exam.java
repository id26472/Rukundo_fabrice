package _26472.q2;

import java.time.LocalDate;

public class Exam extends Course {
    private String examName;
    private int maxMarks;
    private LocalDate examDate;

    public Exam(int id, LocalDate createdDate, LocalDate updatedDate,
                String schoolName, String address, String phoneNumber, String email,
                String departmentName, String departmentCode,
                String teacherName, String subject, String teacherEmail, String teacherPhone,
                String studentName, int rollNumber, String grade, String studentContact,
                String courseName, String courseCode, int creditHours,
                String examName, int maxMarks, LocalDate examDate)
            throws SchoolDataException {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email,
                departmentName, departmentCode, teacherName, subject, teacherEmail, teacherPhone,
                studentName, rollNumber, grade, studentContact, courseName, courseCode, creditHours);
        if (examName == null || examName.trim().isEmpty()) throw new SchoolDataException("Exam name required");
        if (maxMarks <= 0) throw new SchoolDataException("Max marks must be > 0");
        if (examDate == null) throw new SchoolDataException("Exam date required");
        this.examName = examName;
        this.maxMarks = maxMarks;
        this.examDate = examDate;
    }

    public String getExamName() { return examName; }
    public int getMaxMarks() { return maxMarks; }
    public LocalDate getExamDate() { return examDate; }
}
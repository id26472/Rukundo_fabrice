package _26472.q2;

import java.time.LocalDate;
import java.util.Scanner;

public class SchoolMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String id = "26472";

        try {
            System.out.print(id + " Enter Entity ID: ");
            int entityId = sc.nextInt();
            sc.nextLine();
            System.out.print(id + " Enter Created Date (YYYY-MM-DD): ");
            LocalDate createdDate = LocalDate.parse(sc.nextLine());
            System.out.print(id + " Enter Updated Date (YYYY-MM-DD): ");
            LocalDate updatedDate = LocalDate.parse(sc.nextLine());

            System.out.print(id + " Enter School Name: ");
            String schoolName = sc.nextLine();
            System.out.print(id + " Enter Address: ");
            String address = sc.nextLine();
            System.out.print(id + " Enter School Phone (10 digits): ");
            String phone = sc.nextLine();
            System.out.print(id + " Enter School Email: ");
            String email = sc.nextLine();

            System.out.print(id + " Enter Department Name: ");
            String departmentName = sc.nextLine();
            System.out.print(id + " Enter Department Code: ");
            String departmentCode = sc.nextLine();

            System.out.print(id + " Enter Teacher Name: ");
            String teacherName = sc.nextLine();
            System.out.print(id + " Enter Subject: ");
            String subject = sc.nextLine();
            System.out.print(id + " Enter Teacher Email: ");
            String teacherEmail = sc.nextLine();
            System.out.print(id + " Enter Teacher Phone (10 digits): ");
            String teacherPhone = sc.nextLine();

            System.out.print(id + " Enter Student Name: ");
            String studentName = sc.nextLine();
            System.out.print(id + " Enter Roll Number: ");
            int rollNumber = Integer.parseInt(sc.nextLine());
            System.out.print(id + " Enter Grade: ");
            String grade = sc.nextLine();
            System.out.print(id + " Enter Student Contact (10 digits): ");
            String studentContact = sc.nextLine();

            System.out.print(id + " Enter Course Name: ");
            String courseName = sc.nextLine();
            System.out.print(id + " Enter Course Code: ");
            String courseCode = sc.nextLine();
            System.out.print(id + " Enter Credit Hours: ");
            int creditHours = Integer.parseInt(sc.nextLine());

            System.out.print(id + " Enter Exam Name: ");
            String examName = sc.nextLine();
            System.out.print(id + " Enter Max Marks: ");
            int maxMarks = Integer.parseInt(sc.nextLine());
            System.out.print(id + " Enter Exam Date (YYYY-MM-DD): ");
            LocalDate examDate = LocalDate.parse(sc.nextLine());

            System.out.print(id + " Enter Obtained Marks: ");
            int obtainedMarks = Integer.parseInt(sc.nextLine());
            System.out.print(id + " Enter Remarks: ");
            String remarks = sc.nextLine();

            System.out.print(id + " Enter Tuition Fee: ");
            double tuitionFee = Double.parseDouble(sc.nextLine());
            System.out.print(id + " Enter Exam Fee: ");
            double examFee = Double.parseDouble(sc.nextLine());
            System.out.print(id + " Enter Total Fee: ");
            double totalFee = Double.parseDouble(sc.nextLine());

            StudentRecord record = new StudentRecord(
                    entityId, createdDate, updatedDate,
                    schoolName, address, phone, email,
                    departmentName, departmentCode,
                    teacherName, subject, teacherEmail, teacherPhone,
                    studentName, rollNumber, grade, studentContact,
                    courseName, courseCode, creditHours,
                    examName, maxMarks, examDate,
                    obtainedMarks, remarks,
                    tuitionFee, examFee, totalFee
            );

            System.out.println(id + " --- School Management System Record ---");
            System.out.println(id + " School: " + record.getSchoolName() + " | Address: " + record.getAddress());
            System.out.println(id + " Phone: " + record.getPhoneNumber() + ", Email: " + record.getEmail());
            System.out.println(id + " Department: " + record.getDepartmentName() + " (" + record.getDepartmentCode() + ")");
            System.out.println(id + " Teacher: " + record.getTeacherName() + " [" + record.getSubject() + "] | Email: " + record.getTeacherEmail());
            System.out.println(id + " Student: " + record.getStudentName() + ", Roll No: " + record.getRollNumber() +
                    ", Grade: " + record.getGrade() + ", Contact: " + record.getContactNumber());
            System.out.println(id + " Course: " + record.getCourseName() + " (" + record.getCourseCode() + "), Credit Hours: " + record.getCreditHours());
            System.out.println(id + " Exam: " + record.getExamName() + " on " + record.getExamDate() + ", Max: " + record.getMaxMarks());
            System.out.println(id + " Result: " + record.getObtainedMarks() + " marks, Remarks: " + record.getRemarks());
            System.out.printf(id + " Average Marks: %.2f %%\n", record.calculateAverageMarks());
            System.out.println(id + " Fees: Tuition=" + record.getTuitionFee() + ", Exam=" + record.getExamFee() + ", Total=" + record.getTotalFee());

        } catch (SchoolDataException e) {
            System.err.println(id + " Error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println(id + " Unexpected Error: " + e.getMessage());
        }
        sc.close();
    }
}

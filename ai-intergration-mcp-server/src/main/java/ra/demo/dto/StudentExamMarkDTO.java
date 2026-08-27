package ra.demo.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class StudentExamMarkDTO {
    private String studentCode;
    private String fullName;
    private String gender;
    private String className;
    private String subjectName;
    private LocalDate examDate;
    private BigDecimal mark;

    public StudentExamMarkDTO() {
    }

    public StudentExamMarkDTO(String studentCode, String fullName, String gender, String className, String subjectName, LocalDate examDate, BigDecimal mark) {
        this.studentCode = studentCode;
        this.fullName = fullName;
        this.gender = gender;
        this.className = className;
        this.subjectName = subjectName;
        this.examDate = examDate;
        this.mark = mark;
    }

    public String getStudentCode() {
        return studentCode;
    }

    public void setStudentCode(String studentCode) {
        this.studentCode = studentCode;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }

    public LocalDate getExamDate() {
        return examDate;
    }

    public void setExamDate(LocalDate examDate) {
        this.examDate = examDate;
    }

    public BigDecimal getMark() {
        return mark;
    }

    public void setMark(BigDecimal mark) {
        this.mark = mark;
    }
}

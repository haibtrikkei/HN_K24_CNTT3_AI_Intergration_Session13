package ra.demo.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(
        name = "exam_mark",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "unique_student_subject",
                        columnNames = {"student_id", "subject_id"}
                )
        }
)
public class ExamMark {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "exam_mark_id")
    private Integer examMarkId;

    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @ManyToOne
    @JoinColumn(name = "subject_id", nullable = false)
    private Subject subject;

    @Column(name = "exam_date", nullable = false)
    private LocalDate examDate;

    @Column(name = "mark", nullable = false, precision = 4, scale = 2)
    private BigDecimal mark;

    public ExamMark() {
    }

    // Getter & Setter

    public Integer getExamMarkId() {
        return examMarkId;
    }

    public void setExamMarkId(Integer examMarkId) {
        this.examMarkId = examMarkId;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Subject getSubject() {
        return subject;
    }

    public void setSubject(Subject subject) {
        this.subject = subject;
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
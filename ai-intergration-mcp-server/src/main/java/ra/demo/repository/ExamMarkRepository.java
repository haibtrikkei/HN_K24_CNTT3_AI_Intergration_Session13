package ra.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.demo.entity.ExamMark;

import java.util.List;
import java.util.Optional;

public interface ExamMarkRepository extends JpaRepository<ExamMark, Integer> {

    List<ExamMark> findByStudentStudentId(Integer studentId);

    List<ExamMark> findBySubjectSubjectId(Integer subjectId);

    Optional<ExamMark> findByStudentStudentIdAndSubjectSubjectId(
            Integer studentId,
            Integer subjectId
    );

    List<ExamMark> findByMarkGreaterThanEqual(Double mark);

    List<ExamMark> findByMarkLessThan(Double mark);

}
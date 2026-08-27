package ra.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ra.demo.dto.StudentExamMarkDTO;
import ra.demo.entity.Student;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Integer> {

    Optional<Student> findByStudentCode(String studentCode);

    List<Student> findByClassEntityClassId(Integer classId);

    List<Student> findByClassEntityClassCode(String classCode);

    List<Student> findByFullNameContainingIgnoreCase(String fullName);

    List<Student> findAllByClassEntity_ClassId(Integer classEntityClassId);

    List<Student> findAllByClassEntity_ClassCode(String classEntityClassCode);

    @Query("""
    SELECT new ra.demo.dto.StudentExamMarkDTO(
        s.studentCode,
        s.fullName,
        s.gender,
        c.className,
        sb.subjectName,
        em.examDate,
        em.mark
    )
    FROM ClassEntity c
    JOIN c.students s
    JOIN s.examMarks em
    JOIN em.subject sb
""")
    List<StudentExamMarkDTO> getStudentExamMarkDTO();
}

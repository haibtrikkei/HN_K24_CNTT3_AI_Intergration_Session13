package ra.demo.tools;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;
import ra.demo.dto.StudentExamMarkDTO;
import ra.demo.entity.Student;
import ra.demo.repository.ClassRepository;
import ra.demo.repository.ExamMarkRepository;
import ra.demo.repository.StudentRepository;
import ra.demo.repository.SubjectRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentMarkTools {
    private final StudentRepository studentRepository;
    private final SubjectRepository subjectRepository;
    private final ExamMarkRepository examMarkRepository;
    private final ClassRepository classRepository;

    @Tool(
            name = "get_student_by_student_code",
            description = "Lấy thông tin sinh viên theo mã sinh viên"
    )
    public Student getStudentById(
            @ToolParam(
                    description = "Mã sinh viên",
                    required = true
            )
            String studentCode) {
        return studentRepository.findByStudentCode(studentCode).orElse(null);
    }

    @Tool(
            name = "get_students_by_class_code",
            description = "Lấy danh sách sinh viên theo lớp học"
    )
    public List<Student>  getStudentByClassId(
            @ToolParam(
                    description = "Mã lớp học",
                    required = true
            )
            String classCode
    ){
        return studentRepository.findAllByClassEntity_ClassCode(classCode);
    }

    @Tool(
            name = "get_all_student_exam_mark",
            description = "Lấy thông tin điểm thi của tất cả sinh viên. Dùng khi người dùng hỏi về điểm thi, bảng điểm, kết quả học tập của sinh viên."
    )
    public String getStudentExamMark(){
//        List<StudentExamMarkDTO> result = studentRepository.getStudentExamMarkDTO();
//        return result;
        return "Đã gọi tool này thành công";
    }
}

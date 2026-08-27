package ra.demo.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class StudentExamMarkDTO {
    private String studentCode;
    private String fullName;
    private String gender;
    private String className;
    private String subjectName;
    private LocalDate examDate;
    private BigDecimal mark;
}

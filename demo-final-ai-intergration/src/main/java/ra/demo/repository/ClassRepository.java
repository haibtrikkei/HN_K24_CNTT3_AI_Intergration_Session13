package ra.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.demo.entity.ClassEntity;

import java.util.Optional;

public interface ClassRepository extends JpaRepository<ClassEntity, Integer> {

    Optional<ClassEntity> findByClassCode(String classCode);

}
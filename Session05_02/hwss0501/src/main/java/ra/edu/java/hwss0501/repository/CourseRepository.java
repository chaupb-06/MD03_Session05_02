package ra.edu.java.hwss0501.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ra.edu.java.hwss0501.model.entity.Course;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
}

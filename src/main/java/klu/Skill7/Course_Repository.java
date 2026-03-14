package klu.Skill7;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Course_Repository extends JpaRepository<Course, Long> {

    List<Course> findByTitleContainingIgnoreCase(String title);

}

package klu.Skill7;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class Course_Service {

    private final Course_Repository cr;

    public Course_Service(Course_Repository course_rep) {
        this.cr = course_rep;
    }

    public Course addCourse(Course course) {
        return cr.save(course);
    }

    public Course updateCourse(Long id, Course course) {
        Optional<Course> existing = cr.findById(id);

        if (existing.isPresent()) {
            Course c = existing.get();
            c.setTitle(course.getTitle());
            c.setDuration(course.getDuration());
            c.setFee(course.getFee());
            return cr.save(c);
        }

        return null;
    }

    public boolean deleteCourse(Long id) {
        if (cr.existsById(id)) {
            cr.deleteById(id);
            return true;
        }
        return false;
    }

    public List<Course> getAllCourses() {
        return cr.findAll();
    }

    public Course getCourseById(Long id) {
        return cr.findById(id).orElse(null);
    }

    public List<Course> searchCoursesByTitle(String title) {
        return cr.findByTitleContainingIgnoreCase(title);
    }
}

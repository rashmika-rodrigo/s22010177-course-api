package s22010177.aws.lab.course_management;

import jakarta.persistence.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@SpringBootApplication
@RestController
@RequestMapping("/api/courses")
public class CourseApplication {

    private static final String COURSE_NOT_FOUND = "Course Not Found..";

    public static void main(String[] args) {
        SpringApplication.run(CourseApplication.class, args);
    }

    private final CourseRepository repository;

    public CourseApplication(CourseRepository repository) {
        this.repository = repository;
    }

    // READ: Getting all courses
    @GetMapping
    public List<Course> getCourses() {
        return repository.findAll();
    }

    // READ: Getting one course by ID
    @GetMapping("/{id}")
    public Course getCourse(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, COURSE_NOT_FOUND));
    }

    // CREATE: Adding a new course
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Course addCourse(@RequestBody CourseDTO dto) {
        Course course = new Course();
        course.setCourseCode(dto.getCourseCode());
        course.setCourseName(dto.getCourseName());
        course.setLecturerName(dto.getLecturerName());
        course.setDurationWeeks(dto.getDurationWeeks());
        course.setEnrolledStudents(dto.getEnrolledStudents());
        return repository.save(course);
    }

    // UPDATE: Updating course details
    @PutMapping("/{id}")
    public Course updateCourse(@PathVariable Long id,
                               @RequestBody CourseDTO details) {

        Course course = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, COURSE_NOT_FOUND));

        course.setCourseCode(details.getCourseCode());
        course.setCourseName(details.getCourseName());
        course.setLecturerName(details.getLecturerName());
        course.setDurationWeeks(details.getDurationWeeks());
        course.setEnrolledStudents(details.getEnrolledStudents());

        return repository.save(course);
    }

    // DELETE: Deleting a course
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCourse(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, COURSE_NOT_FOUND);
        }

        repository.deleteById(id);
    }
}

// Data Transfer Object
class CourseDTO {
    private String courseCode;
    private String courseName;
    private String lecturerName;
    private Integer durationWeeks;
    private Integer enrolledStudents;

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getLecturerName() {
        return lecturerName;
    }

    public void setLecturerName(String lecturerName) {
        this.lecturerName = lecturerName;
    }

    public Integer getDurationWeeks() {
        return durationWeeks;
    }

    public void setDurationWeeks(Integer durationWeeks) {
        this.durationWeeks = durationWeeks;
    }

    public Integer getEnrolledStudents() {
        return enrolledStudents;
    }

    public void setEnrolledStudents(Integer enrolledStudents) {
        this.enrolledStudents = enrolledStudents;
    }
}

// Course Entity
@Entity
@Table(name = "courses")
class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String courseCode;
    private String courseName;
    private String lecturerName;
    private Integer durationWeeks;
    private Integer enrolledStudents;

    public Course() {}

    public Long getId() {
        return id;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getLecturerName() {
        return lecturerName;
    }

    public void setLecturerName(String lecturerName) {
        this.lecturerName = lecturerName;
    }

    public Integer getDurationWeeks() {
        return durationWeeks;
    }

    public void setDurationWeeks(Integer durationWeeks) {
        this.durationWeeks = durationWeeks;
    }

    public Integer getEnrolledStudents() {
        return enrolledStudents;
    }

    public void setEnrolledStudents(Integer enrolledStudents) {
        this.enrolledStudents = enrolledStudents;
    }
}

// Repository
interface CourseRepository extends JpaRepository<Course, Long> {
}

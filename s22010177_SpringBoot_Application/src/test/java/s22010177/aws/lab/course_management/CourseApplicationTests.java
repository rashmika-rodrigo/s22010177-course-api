package s22010177.aws.lab.course_management;

import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class CourseApplicationTests {

    @Test
    void testCourseCrudOperations() {
        CourseRepository mockRepo = mock(CourseRepository.class);
        CourseApplication app = new CourseApplication(mockRepo);

        Course course = new Course();
        course.setCourseCode("EEI6369");
        course.setCourseName("Cloud Computing");
        course.setLecturerName("Mr. Salik");
        course.setDurationWeeks(12);
        course.setEnrolledStudents(100);

        when(mockRepo.save(any(Course.class))).thenReturn(course);
        when(mockRepo.findAll()).thenReturn(List.of(course));
        when(mockRepo.findById(1L)).thenReturn(Optional.of(course));
        when(mockRepo.findById(99L)).thenReturn(Optional.empty());
        when(mockRepo.existsById(1L)).thenReturn(true);
        when(mockRepo.existsById(99L)).thenReturn(false);

        // Testing Create & Read
        Course created = app.addCourse(course);
        assertEquals("EEI6369", created.getCourseCode());
        assertEquals("Cloud Computing", created.getCourseName());
        assertEquals("Mr. Salik", created.getLecturerName());
        assertEquals(12, created.getDurationWeeks());
        assertEquals(100, created.getEnrolledStudents());

        assertEquals(1, app.getCourses().size());
        assertEquals("EEI6369", app.getCourse(1L).getCourseCode());

        // Testing Update & Delete
        Course updated = app.updateCourse(1L, course);
        assertNotNull(updated);
        assertDoesNotThrow(() -> app.deleteCourse(1L));

        // Testing Not Found branches
        assertThrows(ResponseStatusException.class, () -> app.getCourse(99L));
        assertThrows(ResponseStatusException.class, () -> app.updateCourse(99L, course));
        assertThrows(ResponseStatusException.class, () -> app.deleteCourse(99L));
    }
}

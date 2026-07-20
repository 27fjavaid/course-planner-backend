package com.fatima.courseplanner.service;
import com.fatima.courseplanner.model.Course;
import org.springframework.stereotype.Service;
import java.util.List;
import com.fatima.courseplanner.repository.CourseRepository;

@Service
public class CourseService {
    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> getCourses() {
        return courseRepository.findAll();
    }

    public Course addCourse(Course course) {
        return courseRepository.save(course);
    }

    public Course getCourseByCode(String code) {
        return courseRepository.findById(code).orElse(null);
    }


    public String deleteCourse(String code) {
        if (courseRepository.existsById(code)) {
            courseRepository.deleteById(code);
            return "Course deleted";
        }

        return "Course not found";
    }

    public Course updateCourse(String code, Course updatedCourse) {
        if (courseRepository.existsById(code)) {
            return courseRepository.save(updatedCourse);
        }

        return null;
    }
}

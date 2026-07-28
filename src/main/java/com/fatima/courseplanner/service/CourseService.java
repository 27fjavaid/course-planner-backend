package com.fatima.courseplanner.service;

import com.fatima.courseplanner.model.Course;
import com.fatima.courseplanner.repository.CourseRepository;
import org.springframework.stereotype.Service;
import com.fatima.courseplanner.model.User;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> getCourses(User user) {
        return courseRepository.findByUser(user);
    }

    public Course addCourse(Course course) {
        return courseRepository.save(course);
    }

    public Course getCourseById(Long id) {
        return courseRepository.findById(id).orElse(null);
    }

    public String deleteCourse(Long id) {
        if (courseRepository.existsById(id)) {
            courseRepository.deleteById(id);
            return "Course deleted";
        }

        return "Course not found";
    }

    public Course updateCourse(Long id, Course updatedCourse) {
        if (courseRepository.existsById(id)) {
            updatedCourse.setId(id);
            return courseRepository.save(updatedCourse);
        }

        return null;
    }
}
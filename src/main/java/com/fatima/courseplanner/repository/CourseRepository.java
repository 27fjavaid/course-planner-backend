package com.fatima.courseplanner.repository;
import com.fatima.courseplanner.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, String> {
}

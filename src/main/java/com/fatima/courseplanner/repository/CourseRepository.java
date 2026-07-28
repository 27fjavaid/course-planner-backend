package com.fatima.courseplanner.repository;

import com.fatima.courseplanner.model.Course;
import com.fatima.courseplanner.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {

    List<Course> findByUser(User user);

}

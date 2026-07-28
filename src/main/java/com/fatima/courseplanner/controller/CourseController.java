package com.fatima.courseplanner.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import com.fatima.courseplanner.model.Course;
import java.util.ArrayList;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PutMapping;
import com.fatima.courseplanner.service.CourseService;
import com.fatima.courseplanner.model.User;
import com.fatima.courseplanner.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@RestController
public class CourseController {
    @GetMapping("/courses")
    public List<Course> getCourses() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        User user = userRepository.findByEmail(email).orElseThrow();

        return courseService.getCourses(user);
    }
    @PostMapping("/courses")
    public Course addCourse(@RequestBody Course course) {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        User user = userRepository.findByEmail(email).orElseThrow();

        course.setUser(user);

        return courseService.addCourse(course);
    }
    @GetMapping("/major")
    public String getMajor(){
        return "Computer Science";
    }

    @GetMapping("/courses/{id}")
    public Course getCourseById(@PathVariable Long id){
        return courseService.getCourseById(id);
    }
    @DeleteMapping("/courses/{id}")
    public String deleteCourse(@PathVariable Long id){
        return courseService.deleteCourse(id);
    }

    @PutMapping("/courses/{id}")
    public Course updateCourse(@PathVariable Long id, @RequestBody Course course){
        return courseService.updateCourse(id, course);
    }
    private final CourseService courseService;
    private final UserRepository userRepository;

    public CourseController(CourseService courseService,
                            UserRepository userRepository) {
        this.courseService = courseService;
        this.userRepository = userRepository;
    }

}

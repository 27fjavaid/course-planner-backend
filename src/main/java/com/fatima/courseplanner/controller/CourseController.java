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

@RestController
public class CourseController {
    @GetMapping("/courses")//when someone sends a GET request call this method
    public List<Course> getCourses(){
        return courseService.getCourses();
    }
    @PostMapping("/courses")//add a course
    public Course addCourse(@RequestBody Course course){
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
    public CourseController(CourseService courseService){
        this.courseService = courseService;
    }


}

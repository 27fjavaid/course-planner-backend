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
    @GetMapping("/courses/{code}")
    public Course getCourseByCode(@PathVariable String code){
        return courseService.getCourseByCode(code);
    }
    @DeleteMapping("/courses/{code}")
    public String deleteCourse(@PathVariable String code){
        return courseService.deleteCourse(code);
    }
    @PutMapping("/courses/{code}")
    public Course updateCourse(@PathVariable String code, @RequestBody Course updatedCourse){
        return courseService.updateCourse(code, updatedCourse);
    }
    private final CourseService courseService;
    public CourseController(CourseService courseService){
        this.courseService = courseService;
    }


}

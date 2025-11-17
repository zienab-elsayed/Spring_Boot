package com.example.projectspringboot.controllers;

import com.example.projectspringboot.dto.CourseDto;
import com.example.projectspringboot.services.impls.CourseServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CourseController {

    private CourseServiceImpl courseService;
    @Autowired
    public CourseController(CourseServiceImpl courseService) {
        this.courseService = courseService;
    }

    @GetMapping("/courses")
    public List<CourseDto> getAllCourses(){
        return courseService.findAllCourses();
    }

    @PostMapping("/add/course")
    public CourseDto addCourse(@RequestBody CourseDto courseDto){
        return courseService.createCourse(courseDto);
    }

    @PutMapping("/edit/course")
    public CourseDto editCourse(@RequestBody CourseDto courseDto){
        return courseService.updateCourse(courseDto);
    }

    @DeleteMapping("/delete/course/{id}")
    public void removeCourse(@PathVariable Long id ){
        courseService.deleteCourse(id);
    }
}

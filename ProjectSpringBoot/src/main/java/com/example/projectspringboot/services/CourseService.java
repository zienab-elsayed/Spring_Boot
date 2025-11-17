package com.example.projectspringboot.services;

import com.example.projectspringboot.dto.CourseDto;
import java.util.List;

public interface CourseService {

     CourseDto createCourse(CourseDto courseDto);
     List<CourseDto> findAllCourses();
     CourseDto updateCourse(CourseDto courseDto);
     void deleteCourse(Long id);

}

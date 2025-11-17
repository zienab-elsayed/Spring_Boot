package com.example.projectspringboot.services.impls;

import com.example.projectspringboot.dto.CourseDto;
import com.example.projectspringboot.mapper.CourseMapper;
import com.example.projectspringboot.models.Course;
import com.example.projectspringboot.models.Student;
import com.example.projectspringboot.repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;
import org.springframework.stereotype.Service;
import com.example.projectspringboot.repo.CourseRepo;
import com.example.projectspringboot.services.CourseService;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class CourseServiceImpl implements CourseService {

    private CourseRepo courseRepo;
    private CourseMapper courseMapper;
    private StudentRepo studentRepo;

    @Autowired
    public CourseServiceImpl(CourseRepo courseRepo, CourseMapper courseMapper) {
        this.courseRepo = courseRepo;
        this.courseMapper = courseMapper;
    }

    @Override
    public CourseDto createCourse(CourseDto courseDto) {
        Course course=courseMapper.toEntity(courseDto);
        courseRepo.save(course);
        courseDto.setId(course.getId());
        return courseDto;
    }

    @Override
    public CourseDto updateCourse(CourseDto courseDto) {
        if(Objects.isNull(courseDto.getId())){
            throw new IllegalArgumentException("Id must be send to update");
        }
        Course course=courseMapper.toEntity(courseDto);
        courseRepo.save(course);
        courseDto.setId(course.getId());

        return courseDto;
    }


    @Override
    public List<CourseDto> findAllCourses() {
        List<Course>courses=courseRepo.findAll();
        List<CourseDto> coursesDto =courses.stream().map(course -> courseMapper.toDto(course)).toList();
        return coursesDto;
    }


    @Override
    public void deleteCourse(Long id) {
        if (Objects.isNull(id)) {
            throw new IllegalArgumentException("id must be not null ");
        }
        courseRepo.deleteById(id);
    }
}

package com.example.projectspringboot.mapper;

import com.example.projectspringboot.dto.CourseDto;
import com.example.projectspringboot.models.Course;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
@Mapper(componentModel = "spring")
public interface CourseMapper {
//    @Mapping(source = "instructorId", target = "instructorId")
//    Course toEntity(CourseDto courseDto);
//    @Mapping(source = "instructorId", target = "instructorId")
//    CourseDto toDto(Course course);


    @Mapping(source = "instructor.id", target = "instructorId")
    CourseDto toDto(Course course);

    @Mapping(source = "instructorId", target = "instructor.id")
    Course toEntity(CourseDto courseDto);

    List<Course> toEntityList(List<CourseDto> courseDtos);

    List<CourseDto> toDtoList(List<Course> courses);
}

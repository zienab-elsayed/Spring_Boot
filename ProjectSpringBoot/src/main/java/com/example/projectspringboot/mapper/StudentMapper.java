package com.example.projectspringboot.mapper;

import com.example.projectspringboot.dto.StudentDto;
import com.example.projectspringboot.models.Student;
import org.mapstruct.Mapper;

import java.util.List;
@Mapper(componentModel = "spring")
public interface StudentMapper {

    Student toEntity(StudentDto studentDto);

    StudentDto toDto(Student student);


    List<Student> toEntityList(List<StudentDto> studentsDto);

    List<StudentDto> toDtoList(List<Student> students);
}

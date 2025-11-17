package com.example.projectspringboot.services;

import com.example.projectspringboot.dto.StudentDto;

import java.util.List;

public interface StudentService {

    StudentDto createStudent(StudentDto studentDto);
    StudentDto updateStudent(StudentDto studentDto);
    List<StudentDto> findAllStudent();
    void deleteStudent(Long id);

}

package com.example.projectspringboot.services;

import com.example.projectspringboot.dto.InstructorDto;

import java.util.List;

public interface InstructorService {

    List<InstructorDto> findAllInstructor();
    InstructorDto createInstructor (InstructorDto instructorDto);
    InstructorDto updateInstructor (InstructorDto instructorDto);
    void deleteInstructor ( Long id);
}

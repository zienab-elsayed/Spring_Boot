package com.example.projectspringboot.services.impls;

import com.example.projectspringboot.dto.InstructorDto;
import com.example.projectspringboot.mapper.InstructorMapper;
import com.example.projectspringboot.models.Instructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.projectspringboot.repo.InstructorRepo;
import com.example.projectspringboot.services.InstructorService;

import java.util.List;
import java.util.Objects;

@Service
public class InstructorServiceImpl implements InstructorService {

    private InstructorRepo instructorRepo;
    private InstructorMapper instructorMapper;

    @Autowired
    public InstructorServiceImpl(InstructorRepo instructorRepo, InstructorMapper instructorMapper) {
        this.instructorRepo = instructorRepo;
        this.instructorMapper = instructorMapper;
    }

    @Override
    public List<InstructorDto> findAllInstructor() {
        List<Instructor> instructors = instructorRepo.findAll();
        List<InstructorDto> instructorsDto =instructors.stream().map(instructor -> instructorMapper.toDto(instructor)).toList();
        return instructorsDto;
    }

    @Override
    public InstructorDto createInstructor(InstructorDto instructorDto) {
        Instructor instructor = instructorMapper.toEntity(instructorDto);
        instructorRepo.save(instructor);
        return instructorDto;
    }

    @Override
    public InstructorDto updateInstructor(InstructorDto instructorDto) {
     if(Objects.isNull(instructorDto.getId())){
         throw new IllegalArgumentException("Id must be send to update");
     }
        Instructor instructor = instructorMapper.toEntity(instructorDto);
        instructorRepo.save(instructor);
        return instructorDto;
    }

    @Override
    public void deleteInstructor(Long id) {
       instructorRepo.deleteById(id);
    }
}

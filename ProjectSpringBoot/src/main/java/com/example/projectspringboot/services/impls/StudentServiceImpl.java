package com.example.projectspringboot.services.impls;

import com.example.projectspringboot.dto.StudentDto;
import com.example.projectspringboot.mapper.StudentMapper;
import com.example.projectspringboot.models.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.projectspringboot.repo.StudentRepo;
import com.example.projectspringboot.services.StudentService;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class StudentServiceImpl implements StudentService {

    StudentRepo studentRepo;
    StudentMapper studentMapper;

    @Autowired
    public StudentServiceImpl(StudentRepo studentRepo, StudentMapper studentMapper) {
        this.studentRepo = studentRepo;
        this.studentMapper = studentMapper;
    }

    @Override
    public StudentDto createStudent(StudentDto studentDto) {

        Student student = studentMapper.toEntity(studentDto);
        student = studentRepo.save(student);
        studentDto.setId(student.getId());
        return studentDto;
    }

    @Override
    public StudentDto updateStudent(StudentDto studentDto) {

        if(Objects.isNull(studentDto.getId())){

            throw new IllegalArgumentException("Id must be send to update");
        }
        Student student = studentMapper.toEntity(studentDto);
        student = studentRepo.save(student);
        studentDto.setId(student.getId());
        return studentDto;
    }

    @Override
    public List<StudentDto> findAllStudent() {
        List<Student> students = studentRepo.findAll();

        List<StudentDto> studentsDto = students.stream().map(student -> studentMapper.toDto(student)).collect(Collectors.toList());
        return studentsDto;
    }

    @Override
    public void deleteStudent(Long id) {
        if (Objects.isNull(id)) {
            throw new IllegalArgumentException("id must be not null ");
        }
        studentRepo.deleteById(id);
    }
}

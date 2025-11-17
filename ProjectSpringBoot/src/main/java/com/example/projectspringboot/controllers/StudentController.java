package com.example.projectspringboot.controllers;

import com.example.projectspringboot.dto.StudentDto;
import com.example.projectspringboot.models.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.projectspringboot.services.impls.StudentServiceImpl;

import java.util.List;

@RestController
public class StudentController {

    private StudentServiceImpl studentService;
    @Autowired
    public StudentController(StudentServiceImpl studentService) {
        this.studentService = studentService;
    }


    @GetMapping("/students")
    public List<StudentDto> getStudents(){

        return studentService.findAllStudent();
    }

    @PostMapping("add/student")
   public StudentDto addStudent(@RequestBody StudentDto studentDto){

        return studentService.createStudent(studentDto);
   }
   @PutMapping("edit/student")
    public StudentDto editStudent(@RequestBody StudentDto studentDto){

        return studentService.updateStudent(studentDto);
    }
 @DeleteMapping("/delete/{id}")
   public void removeStudent(@PathVariable Long id){

        studentService.deleteStudent(id);
   }



}

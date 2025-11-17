package com.example.projectspringboot.controllers;

import com.example.projectspringboot.dto.InstructorDto;
import com.example.projectspringboot.services.impls.InstructorServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class InstructorController {

    private InstructorServiceImpl instructorService;
    @Autowired
    public InstructorController(InstructorServiceImpl instructorService) {
        this.instructorService = instructorService;
    }

    @GetMapping("/instructors")
    public List<InstructorDto> findAllInstructors(){
        return instructorService.findAllInstructor();
    }

    @PostMapping("/add/instructor")
    public  InstructorDto addInstructor(@RequestBody InstructorDto instructorDto){
        return instructorService.createInstructor(instructorDto);
    }
   @PutMapping("/edit/instructor")
    public  InstructorDto editInstructor(@RequestBody InstructorDto instructorDto){
        return instructorService.updateInstructor(instructorDto);
    }
    @DeleteMapping("/delete/instructor/{id}")
    public void removeInstructor(@PathVariable  Long id){
        instructorService.deleteInstructor(id);
    }
}


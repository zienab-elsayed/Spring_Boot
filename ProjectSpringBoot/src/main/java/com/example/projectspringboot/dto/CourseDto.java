package com.example.projectspringboot.dto;

import com.example.projectspringboot.models.Student;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@AllArgsConstructor
public class CourseDto {

    private Long id;
    private String courseTitle;
    private String description;
    private Long instructorId;

}

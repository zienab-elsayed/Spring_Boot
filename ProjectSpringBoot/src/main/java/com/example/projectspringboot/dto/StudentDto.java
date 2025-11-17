package com.example.projectspringboot.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
public class StudentDto {

    private Long id;

    private String studentName;

    private String email;



}

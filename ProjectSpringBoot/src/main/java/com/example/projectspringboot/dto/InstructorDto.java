package com.example.projectspringboot.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor

public class InstructorDto {

    private Long id;

    private String instrName;

    private String email;
}



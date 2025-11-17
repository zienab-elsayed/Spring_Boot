package com.example.projectspringboot.mapper;

import com.example.projectspringboot.dto.InstructorDto;
import com.example.projectspringboot.models.Instructor;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface InstructorMapper {

    Instructor toEntity(InstructorDto instructorDto);

    InstructorDto toDto(Instructor instructor);

    List<Instructor> toEntityList(List<InstructorDto> instructorDtos);

    List<InstructorDto>  toDtoList(List<Instructor> instructors);
}

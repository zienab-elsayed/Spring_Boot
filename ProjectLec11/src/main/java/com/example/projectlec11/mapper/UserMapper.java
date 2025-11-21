package com.example.projectlec11.mapper;

import com.example.projectlec11.dto.UserDto;
import com.example.projectlec11.models.User_55;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel="spring")
public interface UserMapper {

    User_55 toEntity(UserDto userDto);
    UserDto toDto(User_55 user55);

    List<User_55> toEntityList(List<UserDto> usersDto);
    List<UserDto> toDtoList(List<User_55> user55);
}

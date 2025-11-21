package com.example.projectlec11.services;

import com.example.projectlec11.dto.UserDto;
import org.apache.catalina.User;

import java.util.List;

public interface UserService {

    List<UserDto> getAllUsers();
    List<UserDto> getAllUsersWithPosts();
    UserDto getUserById(Long id);
    UserDto createUser(UserDto userDto);
    UserDto updateUser(UserDto userDto);
    void deleteUser(Long id);
}

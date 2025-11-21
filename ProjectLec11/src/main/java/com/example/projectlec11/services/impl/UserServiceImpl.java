package com.example.projectlec11.services.impl;

import com.example.projectlec11.dto.PostDto;
import com.example.projectlec11.dto.UserDto;
import com.example.projectlec11.mapper.PostMapper;
import com.example.projectlec11.mapper.UserMapper;
import com.example.projectlec11.models.User_55;
import com.example.projectlec11.repos.UserRepo;
import com.example.projectlec11.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {
    private UserRepo userRepo;
    private UserMapper userMapper;
    private PostMapper postMapper;

    @Autowired
    public UserServiceImpl(UserRepo userRepo ,UserMapper userMapper,PostMapper postMapper) {

        this.userRepo = userRepo;
        this.userMapper=userMapper;
        this.postMapper=postMapper;
    }

    @Override
    public List<UserDto> getAllUsers() {
        List<User_55> users = userRepo.findAll();
        List<UserDto> userDtos =users.stream().map(user -> userMapper.toDto(user)).collect(Collectors.toList());
        return userDtos;
    }

    @Override
    public List<UserDto> getAllUsersWithPosts() {
        List<User_55> users = userRepo.findAllUsersAndPosts();
        List<UserDto> userDtos =users.stream().map(user -> userMapper.toDto(user)).collect(Collectors.toList());
        return userDtos;


//        List<UserDto> userDtos = users.stream().map(user -> {
//            // حوّل User لـ UserDto
//            UserDto userDto = userMapper.toDto(user);
//
//            if(user.getPosts() != null) {
//                // حوّل كل Post في اللستة لـ PostDto
//                List<PostDto> postDtos = user.getPosts().stream()
//                        .map(post -> {
//                            PostDto postDto = postMapper.toDto(post);
//
//                            // عشان نتجنب حلقة مفرغة بين User و Post
//                            postDto.setUserDto(null);
//                            postDto.setUser_id(user.getId());
//
//                            return postDto;
//                        })
//                        .collect(Collectors.toList());
//
//                // ضيف اللستة دي للـ UserDto
//                userDto.setPosts(postDtos);
//            }
//
//            return userDto;
//        }).collect(Collectors.toList());
//
//        return userDtos;
    }



    @Override
    public UserDto getUserById(Long id) {
       Optional<User_55> userOptional = userRepo.findById(id);
       User_55 user = userOptional.get();
        return userMapper.toDto(user);
    }

    @Override
    public UserDto createUser(UserDto userDto) {
        User_55 user55 = userMapper.toEntity(userDto);
        userRepo.save(user55);
        userDto.setId(user55.getId());
        return userDto;
    }

    @Override
    public UserDto updateUser(UserDto userDto) {
        if(Objects.isNull(userDto.getId())){
            throw new IllegalArgumentException("Id must send with data for update");
        }
        User_55 user55 = userMapper.toEntity(userDto);
        userRepo.save(user55);
        return userDto;
    }

    @Override
    public void deleteUser(Long id) {
        userRepo.deleteById(id);

    }
}

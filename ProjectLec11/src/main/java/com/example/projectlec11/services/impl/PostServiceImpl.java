package com.example.projectlec11.services.impl;

import com.example.projectlec11.dto.PostDto;
import com.example.projectlec11.dto.UserDto;
import com.example.projectlec11.mapper.PostMapper;
import com.example.projectlec11.mapper.UserMapper;
import com.example.projectlec11.models.Post;
import com.example.projectlec11.models.User_55;
import com.example.projectlec11.repos.PostRepo;
import com.example.projectlec11.repos.UserRepo;
import com.example.projectlec11.services.PostService;
import com.fasterxml.jackson.annotation.JsonInclude;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service

public class PostServiceImpl implements PostService {

    private  PostMapper postMapper;
    private PostRepo postRepo;
    private UserRepo userRepo;
    private UserMapper userMapper;
     @Autowired
    public PostServiceImpl(PostRepo postRepo, PostMapper postMapper ,UserMapper userMapper ,UserRepo userRepo) {
        this.postRepo = postRepo;
         this.postMapper = postMapper;
         this.userMapper=userMapper;
         this.userRepo=userRepo;
     }

    @Override
    public List<PostDto> getAllPost() {
         List<Post> posts = postRepo.findAll();
         List<PostDto> postsDto=posts.stream().map(postMapper::toDto).toList();
                                                   //postMapper.toDto(post)
        return postsDto;
    }

    @Override
    public PostDto getPostById(Long id) {
         Optional<Post> postOptional = postRepo.findById(id);
         Post post =postOptional.get();
         PostDto postDto =postMapper.toDto(post);
         return postDto;
    }

    @Override
    public List<PostDto> getAllPostsByUseId(Long id) {
         List<Post> posts =postRepo.findAllPostsByUserId(id);
         List<PostDto> postDtos =posts.stream().map(post -> postMapper.toDto(post)).toList();

        return postDtos;
    }


    @Override
    public PostDto createPost(PostDto postDto) {

        Post post = postMapper.toEntity(postDto);


        User_55 existingUser = userRepo.findById(postDto.getUser_id())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + postDto.getUser_id()));

        // 3) ربط المستخدم (الذي وجدناه في الداتابيز) بالبوست
        post.setUser(existingUser);
        Post savedPost = postRepo.save(post);
        postDto.setId(savedPost.getId());
        postDto.setUserDto(userMapper.toDto(existingUser));

        return postDto;
    }

    @Override
    public PostDto updatePost(PostDto postDto) {
         if(Objects.isNull(postDto.getId())){
             throw new IllegalArgumentException("Id must be sent with data to update");
         }
        Post post =postMapper.toEntity(postDto);
        postRepo.save(post);
        return postDto;
    }

    @Override
    public void deletePost(Long id) {
         postRepo.deleteById(id);
    }






}

package com.example.projectlec11.services;

import com.example.projectlec11.dto.PostDto;
 

import java.util.List;

public interface PostService {
    
    List<PostDto> getAllPost();
    PostDto getPostById(Long id);
    List<PostDto> getAllPostsByUseId(Long Id);
    PostDto createPost(PostDto postDto);
    PostDto updatePost(PostDto postDto);
    void deletePost(Long id);
    
}

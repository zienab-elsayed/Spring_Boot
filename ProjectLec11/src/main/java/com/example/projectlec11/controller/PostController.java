package com.example.projectlec11.controller;

import com.example.projectlec11.dto.PostDto;
import com.example.projectlec11.services.impl.PostServiceImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

@RestController
public class PostController {

    private PostServiceImpl postService;
    @Autowired
    public PostController(PostServiceImpl postService) {
        this.postService = postService;
    }
    @GetMapping("/posts")
    public ResponseEntity<List<PostDto>> getAllPost (){
        return ResponseEntity.ok(postService.getAllPost());
    }

    @GetMapping("/get/post/{id}")
    public ResponseEntity<PostDto> getPostById(@PathVariable Long id)   {
        return ResponseEntity.ok(postService.getPostById(id));
    }

    @GetMapping("/get/postsByUserId/{id}")
    public ResponseEntity<List<PostDto>> getAllPostsByUserId(@PathVariable Long id){
        return ResponseEntity.ok(postService.getAllPostsByUseId(id));
    }

    @PostMapping("/add/post")
    public ResponseEntity<PostDto> addPost(@RequestBody @Valid  PostDto postDto) throws URISyntaxException {
        return ResponseEntity.created(new URI("/add/post")).body(postService.createPost(postDto));
    }

    @PutMapping("/update/post")
    public ResponseEntity<PostDto> updatePost(@RequestBody @Valid PostDto postDto) throws URISyntaxException {
        return ResponseEntity.created(new URI("/update/post")).body(postService.updatePost(postDto));
    }

    @DeleteMapping("/delete/post/{id}")
    public ResponseEntity<Void> removePost(@PathVariable Long id) {
        postService.deletePost(id);
        return ResponseEntity.noContent().build();
    }
}

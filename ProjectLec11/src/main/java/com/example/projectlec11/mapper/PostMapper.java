package com.example.projectlec11.mapper;

import com.example.projectlec11.dto.PostDto;
import com.example.projectlec11.models.Post;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
@Mapper(componentModel="spring")
public interface PostMapper {


    Post toEntity(PostDto postDto);
    @Mapping(target = "id",ignore = true) //to not return the id of Post
    PostDto toDto(Post post);

    List<Post> toEntityList(List<PostDto> postsDto);
    List<PostDto> toDtoList(List<Post> posts);

}

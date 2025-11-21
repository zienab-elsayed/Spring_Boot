package com.example.projectlec11.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;


@Setter
@Getter
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PostDto {

    private Long id;
    @NotBlank(message = "post.text.notBlank")
    @Size(min = 20,message = "post.text.size") // we here throw the key of the message that exist at file of i18n
    private String text;

    private String imagePath;

    private UserDto userDto;
    private Long user_id;


}

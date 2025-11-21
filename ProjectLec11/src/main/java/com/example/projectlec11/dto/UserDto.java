package com.example.projectlec11.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.w3c.dom.stylesheets.LinkStyle;

import java.util.List;

@Setter
@Getter
@AllArgsConstructor
public class UserDto {

    private Long id;
    @NotBlank(message = "user.name.notBlank")
    @Size(min = 7,message = "user.name.size")
    private String name;
    @Min(value = 18,message = "user.age.min")
    private float age;
    //@Pattern(regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$",message="")
    private String password;
    private List<PostDto> postDtos;

}

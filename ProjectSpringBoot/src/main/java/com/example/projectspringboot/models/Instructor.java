package com.example.projectspringboot.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
public class Instructor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String instrName;
    @Column(nullable = false,unique=true)
    private String email;

    @OneToMany(mappedBy = "instructor")
    private List<Course> courses;

  public Instructor(){}
}

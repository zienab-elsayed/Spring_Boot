package com.example.projectspringboot.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@Entity
@AllArgsConstructor
public class Student {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

   @Column(nullable = false)
    private String studentName;

  @Column(nullable = false,unique = true)
    private String email;

   @ManyToMany(mappedBy = "students")
   private List<Course> courses;

    public Student(){}


}

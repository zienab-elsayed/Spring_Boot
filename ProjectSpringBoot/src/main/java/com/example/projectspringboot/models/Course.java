package com.example.projectspringboot.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Setter
@Getter
@AllArgsConstructor
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,unique = true)
    private String courseTitle;

    @Column
    private String description;

    @ManyToMany
    @JoinTable(name = "Students_Courses"
            ,joinColumns =@JoinColumn(name = "COS_ID"),
           inverseJoinColumns = @JoinColumn(name = "Stu_ID"))
    private List<Student> students;

    @ManyToOne
    @JoinColumn(nullable = false)
    private Instructor instructor;

    public Course() {

    }
}

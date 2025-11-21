package com.example.projectlec11.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@AllArgsConstructor
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String text;
    @Column(nullable = false)
    private String imagePath;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn
    private User_55 user;



    public Post(){}
}

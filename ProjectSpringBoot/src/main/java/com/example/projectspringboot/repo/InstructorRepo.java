package com.example.projectspringboot.repo;

import com.example.projectspringboot.models.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InstructorRepo extends JpaRepository<Instructor,Long> {
}

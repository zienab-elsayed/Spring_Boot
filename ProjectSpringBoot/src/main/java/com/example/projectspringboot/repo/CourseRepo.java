package com.example.projectspringboot.repo;

import com.example.projectspringboot.models.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepo extends JpaRepository<Course,Long> {
}

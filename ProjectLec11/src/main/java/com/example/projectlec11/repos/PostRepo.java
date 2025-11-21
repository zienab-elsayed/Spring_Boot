package com.example.projectlec11.repos;

import com.example.projectlec11.models.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostRepo extends JpaRepository<Post,Long> {
    //@Query(value = "select * from post where user_id = :id ",nativeQuery = true)
    List<Post> findAllPostsByUserId(  Long id);


}

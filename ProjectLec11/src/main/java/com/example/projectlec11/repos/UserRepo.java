package com.example.projectlec11.repos;

import com.example.projectlec11.models.User_55;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepo extends JpaRepository<User_55,Long> {

    @Query(value = "SELECT u.id,u.NAME ,u.AGE ,u.password,p.IMAGE_PATH ,p.TEXT  FROM USER_55 u JOIN post p ON(u.ID =p.USER_ID)",nativeQuery = true)
    List<User_55> findAllUsersAndPosts();
}

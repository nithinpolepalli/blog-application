package com.nithin.blog_application.repositories;

import com.nithin.blog_application.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends  JpaRepository<User,Integer> {


    User findByName(String username);

}

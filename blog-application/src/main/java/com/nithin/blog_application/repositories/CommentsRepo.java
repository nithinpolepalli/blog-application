package com.nithin.blog_application.repositories;

import com.nithin.blog_application.entities.Comment;
import org.hibernate.type.descriptor.converter.spi.JpaAttributeConverter;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentsRepo extends JpaRepository<Comment, Integer> {


}

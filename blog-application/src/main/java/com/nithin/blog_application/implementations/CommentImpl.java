package com.nithin.blog_application.implementations;

import com.nithin.blog_application.Payloads.CommentDto;
import com.nithin.blog_application.entities.Comment;
import com.nithin.blog_application.entities.Post;
import com.nithin.blog_application.entities.User;
import com.nithin.blog_application.exceptions.ResourceNotFoundException;
import com.nithin.blog_application.repositories.CommentsRepo;
import com.nithin.blog_application.repositories.PostsRepo;
import com.nithin.blog_application.repositories.UserRepo;
import com.nithin.blog_application.services.CommentService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class CommentImpl implements CommentService {

    @Autowired
    CommentsRepo repo;


    @Autowired
    ModelMapper modelMapper;

    @Autowired
    PostsRepo postsRepo;

    @Autowired
    UserRepo userRepo;


    @Override
    public void deleteComment(Integer commentId) {

        repo.deleteById(commentId);

    }

    @Override
    public CommentDto createComment(Integer postId, Integer userId, CommentDto commentDto) {
        Comment comment = CommentDtoToComment(commentDto);
        User user = userRepo.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User", "Id" , userId));
        comment.setUser(user);
        Post post = postsRepo.findById(postId).orElseThrow(() -> new ResourceNotFoundException("Post", "Id" , postId));
        comment.setPost(post);
        Comment savedComment = repo.save(comment);
        return CommentToCommentDto(savedComment);
    }



    CommentDto CommentToCommentDto(Comment Comment) {
        return modelMapper.map(Comment, CommentDto.class);
    }

    Comment CommentDtoToComment(CommentDto CommentDto) {
        return modelMapper.map(CommentDto, Comment.class);
    }


}

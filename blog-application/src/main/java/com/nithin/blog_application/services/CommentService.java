package com.nithin.blog_application.services;

import com.nithin.blog_application.Payloads.CommentDto;

public interface CommentService {

    void deleteComment(Integer commentId);

    CommentDto createComment(Integer postId, Integer userId, CommentDto commentDto);

//    CommentDto updateComment(Integer commentId, CommentDto commentDto);
//
//    CommentDto getCommentById(Integer commentId);
//
//    Integer getCommentsCountByPost(Integer postId);
//
//    Integer getCommentsCountByUser(Integer userId);









}

package com.sonali.blog.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sonali.blog.entities.Comment;

public interface CommentRepo  extends JpaRepository<Comment	, Integer> {

}

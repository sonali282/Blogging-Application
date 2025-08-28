package com.sonali.blog.services;

import java.util.List;

import com.sonali.blog.entities.Post;
import com.sonali.blog.payloads.PostDto;
import com.sonali.blog.payloads.PostResponse;

public interface PostService {
	
	//create
	PostDto createPost(PostDto postDto, int userId, int categoryId);
	
	//update
	PostDto updatePost(PostDto postDto, int postId);
	
	//delete
    void deletePost(int postId);
	
	//getById
    PostDto getPostById(int postId);
	
	//getAll
    PostResponse getAllPost(int pageNumber, int pageSize, String sortBy, String sortDir);
    
    //get post by category
    List<PostDto> getAllPostByCategory(int categoryId);
    
    // get all post by user
    List<PostDto> getAllPostByUser(int userId);
    
    //search posts
    List<PostDto> searchPosts(String keyword);

}

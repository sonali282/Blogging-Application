package com.sonali.blog.services;

import java.util.List;


import com.sonali.blog.payloads.CategoryDto;


public interface CategoryService {
	
	//create
	 CategoryDto createCategory(CategoryDto categoryDto);
	
	//update
	CategoryDto updateCategory(CategoryDto categoryDto, int categoryId);
	
	//delete
	void deleteCategory(int categoryId);
		
	
	//get
	CategoryDto getCategoryById(int categoryId);
	
	
	//getAll
	List<CategoryDto> getAllCategory();
	
	

}

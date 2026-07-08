package com.ecom.productcatalog.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ecom.productcatalog.model.Category;
import com.ecom.productcatalog.repository.CategoryRepository;

@Service
public class CategoryServiceImpl implements CategoryService{
	
	private CategoryRepository categoryRepository;

	public CategoryServiceImpl(CategoryRepository categoryRepository) {
		this.categoryRepository = categoryRepository;
	}

	@Override
	public List<Category> getAllCategory() {
		List<Category> allCategories = categoryRepository.findAll();
		return allCategories;
	}
	
	

}

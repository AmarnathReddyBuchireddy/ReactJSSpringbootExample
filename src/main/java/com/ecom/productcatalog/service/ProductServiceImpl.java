package com.ecom.productcatalog.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ecom.productcatalog.model.Product;
import com.ecom.productcatalog.repository.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService{
	
	private ProductRepository productRepository;

	public ProductServiceImpl(ProductRepository productRepository) {
		this.productRepository = productRepository;
	}

	@Override
	public List<Product> getAllProducts() {
		return productRepository.findAll();
	}
	
	
	@Override
	public List<Product> getProductByCategory(Long categoryId) {
		List<Product> getAllProductcategoryByid = productRepository.findByCategoryId(categoryId);
		return getAllProductcategoryByid;
	}

}

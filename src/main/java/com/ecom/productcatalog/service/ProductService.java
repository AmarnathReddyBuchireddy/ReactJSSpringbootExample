package com.ecom.productcatalog.service;

import java.util.List;

import com.ecom.productcatalog.model.Product;

public interface ProductService {
	
	List<Product> getAllProducts();
	List<Product> getProductByCategory(Long categoryId);

}

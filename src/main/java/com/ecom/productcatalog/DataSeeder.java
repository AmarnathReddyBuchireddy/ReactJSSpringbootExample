package com.ecom.productcatalog;

import java.util.Arrays;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.ecom.productcatalog.model.Category;
import com.ecom.productcatalog.model.Product;
import com.ecom.productcatalog.repository.CategoryRepository;
import com.ecom.productcatalog.repository.ProductRepository;

@Component
public class DataSeeder implements CommandLineRunner {

	private ProductRepository productRepository;
	private CategoryRepository categoryRepository;

	public DataSeeder(ProductRepository productRepository, CategoryRepository categoryRepository) {
		this.productRepository = productRepository;
		this.categoryRepository = categoryRepository;
	}

	@Override
	public void run(String... args) throws Exception {

		productRepository.deleteAll();
		categoryRepository.deleteAll();

		Category electronics = new Category();
		electronics.setName("Electronics");

		Category clothing = new Category();
		clothing.setName("Clothing");

		Category home = new Category();
		home.setName("Home and Kitchen");

		categoryRepository.saveAll(Arrays.asList(electronics, clothing, home));

		Product phone = new Product();
		phone.setName("Smart phone");
		phone.setDescription("Latest model smart phone with amazing features");
		phone.setImageUrl("https://placehold.co/600x400");
		phone.setPrice(699.999);
		phone.setCategory(electronics);

		Product laptop = new Product();
		laptop.setName("Laptop");
		laptop.setDescription("High performance laptop for work and play");
		laptop.setImageUrl("https://placehold.co/600x400");
		laptop.setPrice(999.999);
		laptop.setCategory(electronics);

		Product jacket = new Product();
		jacket.setName("Winter jocket");
		jacket.setDescription("Warm and cozy jacket for winter");
		jacket.setImageUrl("https://placehold.co/600x400");
		jacket.setPrice(129.999);
		jacket.setCategory(clothing);

		Product blender = new Product();
		blender.setName("Blender");
		blender.setDescription("High-speed blender for smothies and more");
		blender.setImageUrl("https://placehold.co/600x400");
		blender.setPrice(89.999);
		blender.setCategory(home);

		productRepository.saveAll(Arrays.asList(phone, laptop, jacket, blender));
	}

}

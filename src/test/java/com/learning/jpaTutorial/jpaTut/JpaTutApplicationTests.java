package com.learning.jpaTutorial.jpaTut;

import com.learning.jpaTutorial.jpaTut.entities.ProductEntity;
import com.learning.jpaTutorial.jpaTut.repositories.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@SpringBootTest
class JpaTutApplicationTests {

	@Autowired
	ProductRepository productRepository;

	@Test
	void contextLoads() {
	}

//	@Test
//	void testRepository(){
//		ProductEntity productEntity = ProductEntity
//				.builder()
//				.sku("parle-44333")
//				.title("Parle G Biscuit")
//				.price(BigDecimal.valueOf(1234.44))
//				.quantity(123)
//				.build();
//
//		ProductEntity savedProductEntity = productRepository.save(productEntity);
//		System.out.println(savedProductEntity);
//	}

	@Test
	void fetchData(){
		List<ProductEntity> products = productRepository.findAll();
		products.forEach(System.out::println);
	}

	@Test
	void fetchByTitle(){
		List<ProductEntity> products = productRepository.findByTitle("Pepsi");
		products.forEach(System.out::println);
	}

	@Test
	void fetchByCreatedAtAfter(){
		List<ProductEntity> products = productRepository.findByCreatedAtAfter(
				LocalDateTime.of(2024,1,1,0,0,0,0)
		);
		products.forEach(System.out::println);
	}

	@Test
	void fetchByQtyAndPrice(){
		List<ProductEntity> products = productRepository.findByQuantityAndPrice(
				123,BigDecimal.valueOf(123.44)
		);
		products.forEach(System.out::println);
	}

	@Test
	void searchByTitle(){
		List<ProductEntity> products = productRepository.findByTitleLike("%pep%");
		products.forEach(System.out::println);
	}

	@Test
	void searchByTitleV1(){
		List<ProductEntity> products = productRepository.findByTitleContaining("pep");
		products.forEach(System.out::println);
	}

	// For Like -> need to include %...% to denote to
	// find/search all records with title containing the word, IgnoreCase for case insensitive search
	@Test
	void searchByTitleIgnoreCase(){
		List<ProductEntity> products = productRepository.findByTitleLikeIgnoreCase("%PEp%");
		products.forEach(System.out::println);
	}

	// Containing -> does not require %...% as it itself denotes that
	@Test
	void searchByTitleV1IgnoreCase(){
		List<ProductEntity> products = productRepository.findByTitleContainingIgnoreCase("pEp");
		products.forEach(System.out::println);
	}

	@Test
	void findByTitleAndPrice(){
		Optional<ProductEntity> productEntity = productRepository.findByTitleAndPrice("Parle G Biscuit",BigDecimal.valueOf(1234.44));
		productEntity.ifPresent(System.out::println);
	}

	@Test
	void findByTitleAndPriceCustomQuery(){
		Optional<ProductEntity> productEntity = productRepository.findByTitleAndPriceCustomQuery("Parle G Biscuit",BigDecimal.valueOf(1234.44));
		productEntity.ifPresent(System.out::println);
	}

	@Test
	void findTitleByTitleAndPriceCustomQuery(){
		Optional<String> title = productRepository.findTitleByTitleAndPriceCustomQuery("Parle G Biscuit",BigDecimal.valueOf(1234.44));
		title.ifPresent(System.out::println);
	}
}

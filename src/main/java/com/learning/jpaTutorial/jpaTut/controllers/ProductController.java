package com.learning.jpaTutorial.jpaTut.controllers;

import com.learning.jpaTutorial.jpaTut.entities.ProductEntity;
import com.learning.jpaTutorial.jpaTut.repositories.ProductRepository;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "/products")
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping
    public List<ProductEntity> findAllProducts() {
        return productRepository.findByOrderByPrice();
    }

    @GetMapping(path = "/sorted")
    public List<ProductEntity> findAllProductsSorted(
            @RequestParam(defaultValue = "id") String sortByFieldName
    ) {
//        Sort sortOrder = Sort.by(
//                Sort.Direction.ASC,
//                sortByFieldName,
//                "price",
//                "sku"
//        );
        Sort sortOrder = Sort.by(
                Sort.Direction.DESC,
                sortByFieldName,
                "price",
                "sku"
        );
        return productRepository.findBy(sortOrder);
    }

    @GetMapping(path = "/sorted/multiple-keys")
    public List<ProductEntity> findAllProductsSortedWithMultipleKeys(
            @RequestParam(defaultValue = "id") String sortByFieldName
    ) {
        Sort sortOrder = Sort.by(
                Sort.Order.asc(sortByFieldName),
                Sort.Order.desc("price"),
                Sort.Order.asc("quantity")
        );
        return productRepository.findBy(sortOrder);
    }
}

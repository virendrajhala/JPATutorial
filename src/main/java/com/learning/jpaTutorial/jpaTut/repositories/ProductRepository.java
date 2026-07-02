package com.learning.jpaTutorial.jpaTut.repositories;

import com.learning.jpaTutorial.jpaTut.entities.ProductEntity;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity,Long> {
    List<ProductEntity> findByTitle(String name);

    List<ProductEntity> findByCreatedAtAfter(LocalDateTime after);

    List<ProductEntity> findByQuantityAndPrice(int i, BigDecimal valueOf);

    List<ProductEntity> findByTitleLike(String s);

    List<ProductEntity> findByTitleContaining(String pep);

    List<ProductEntity> findByTitleLikeIgnoreCase(String s);

    List<ProductEntity> findByTitleContainingIgnoreCase(String pep);

    Optional<ProductEntity> findByTitleAndPrice(String title, BigDecimal price);

    // both type of below queries can be used, make sure to use the exact entity class name
    // as JPQL understands only java perspective and not sql
    // also use the same field names as well.

//    @Query("select p from ProductEntity p where p.title=?1 and p.price=?2")
    @Query("select p from ProductEntity p where p.title=:title and p.price=:price")
    Optional<ProductEntity> findByTitleAndPriceCustomQuery(String title, BigDecimal price);

    @Query("select p.title,p.price from ProductEntity p where p.title=:title and p.price=:price")
    Optional<String> findTitleByTitleAndPriceCustomQuery(String title, BigDecimal price);


    List<ProductEntity> findByOrderByPrice();

    List<ProductEntity> findBy(Sort sort);
}

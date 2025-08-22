package com.shaon.e_commerce.repository;

import com.shaon.e_commerce.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {


    @Query("SELECT p FROM Product p")
    @org.springframework.data.jpa.repository.QueryHints({
            @jakarta.persistence.QueryHint(name = "org.hibernate.cacheable", value = "true"),
            @jakarta.persistence.QueryHint(name = "org.hibernate.cacheRegion", value = "productCache")
    })
    Page<Product> findAllProducts(Pageable pageable);

}

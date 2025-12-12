package com.ecommerce.product.repository;

import com.ecommerce.product.model.Product;
import com.ecommerce.product.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByActiveTrue();


    //Adding custom query using @Query,using @query annotation we can specify any sort of
    // complex conditions that the inbuilt method os JPA repository doesn't fullfill.
    @Query("Select p from products p where p.active =true and p.stockQty >0 and lower (p.name) like lower(concat('%', :keyword, '%')) ")
    List<Product> searchProducts(@Param("keyword") String keyword);
}

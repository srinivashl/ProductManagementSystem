package com.example.productmanagement.repository;
import com.example.productmanagement.entity.Product;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import java.math.BigDecimal;
import java.util.List;
public interface ProductRepository extends JpaRepository<Product, Integer> {
 List<Product> findByPriceGreaterThanEqual(BigDecimal minPrice);
 List<Product> findByCategoryIgnoreCase(String category);
 // @Query makes the requested TopN method name a valid, pageable quantity-descending query.
 @Query("select p from Product p order by p.quantity desc")
 List<Product> findTopNByOrderByQuantityDesc(Pageable pageable);
}

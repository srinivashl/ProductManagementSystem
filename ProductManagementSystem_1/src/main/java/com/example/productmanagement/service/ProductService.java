package com.example.productmanagement.service;
import com.example.productmanagement.dto.ProductDTO;
import java.math.BigDecimal;
import java.util.List;
public interface ProductService {
 ProductDTO addProduct(ProductDTO dto);
 List<ProductDTO> getAllProducts();
 ProductDTO getProductById(Integer id);
 ProductDTO updateProduct(Integer id, ProductDTO dto);
 void deleteProduct(Integer id);
 List<ProductDTO> getProductsByMinPrice(BigDecimal minPrice);
 List<ProductDTO> getProductsByCategory(String category);
 List<ProductDTO> getTopStockProducts(Integer limit);
}

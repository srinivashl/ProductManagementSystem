package com.example.productmanagement.controller;
import com.example.productmanagement.dto.ProductDTO;
import com.example.productmanagement.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;
@RestController
@RequestMapping("/api/v1/products")
@CrossOrigin
public class ProductController {
 private final ProductService service;
 public ProductController(ProductService service){this.service=service;}
 @PostMapping public ResponseEntity<ProductDTO> addProduct(@Valid @RequestBody ProductDTO dto){return ResponseEntity.status(HttpStatus.CREATED).body(service.addProduct(dto));}
 @GetMapping public List<ProductDTO> getAllProducts(){return service.getAllProducts();}
 @GetMapping("/{productId}") public ProductDTO getProduct(@PathVariable Integer productId){return service.getProductById(productId);}
 @PutMapping("/{productId}") public ProductDTO updateProduct(@PathVariable Integer productId,@Valid @RequestBody ProductDTO dto){return service.updateProduct(productId,dto);}
 @DeleteMapping("/{productId}") public ResponseEntity<Void> deleteProduct(@PathVariable Integer productId){service.deleteProduct(productId);return ResponseEntity.noContent().build();}
 @GetMapping("/reports/price") public List<ProductDTO> byPrice(@RequestParam BigDecimal minPrice){return service.getProductsByMinPrice(minPrice);}
 @GetMapping("/reports/category") public List<ProductDTO> byCategory(@RequestParam String category){return service.getProductsByCategory(category);}
 @GetMapping("/reports/top-stock") public List<ProductDTO> topStock(@RequestParam(defaultValue="5") Integer limit){return service.getTopStockProducts(limit);}
}

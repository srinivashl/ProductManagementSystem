package com.example.productmanagement.service;
import com.example.productmanagement.dto.ProductDTO;
import com.example.productmanagement.entity.Product;
import com.example.productmanagement.exception.ResourceNotFoundException;
import com.example.productmanagement.repository.ProductRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;
@Service
@Transactional
public class ProductServiceImpl implements ProductService {
 private static final int LOW_STOCK_THRESHOLD = 5;
 private final ProductRepository repository;
 public ProductServiceImpl(ProductRepository repository){this.repository=repository;}
 private Product toEntity(ProductDTO d){
  if(d.getPrice()==null || d.getPrice().compareTo(BigDecimal.ZERO)<=0) throw new IllegalArgumentException("Price must be greater than 0.00");
  if(d.getQuantity()==null || d.getQuantity()<0) throw new IllegalArgumentException("Quantity must be greater than or equal to 0");
  Product p=new Product(); p.setProductName(d.getProductName().trim()); p.setCategory(d.getCategory().trim());
  p.setPrice(d.getPrice()); p.setQuantity(d.getQuantity()); return p;
 }
 private ProductDTO toDto(Product p){
  ProductDTO d=new ProductDTO(); d.setProductId(p.getProductId()); d.setProductName(p.getProductName());
  d.setCategory(p.getCategory()); d.setPrice(p.getPrice()); d.setQuantity(p.getQuantity());
  d.setLowStock(p.getQuantity()<LOW_STOCK_THRESHOLD); return d;
 }
 private List<ProductDTO> convert(List<Product> products){return products.stream().map(this::toDto).collect(Collectors.toList());}
 public ProductDTO addProduct(ProductDTO dto){return toDto(repository.save(toEntity(dto)));}
 @Transactional(readOnly=true) public List<ProductDTO> getAllProducts(){return convert(repository.findAll());}
 @Transactional(readOnly=true) public ProductDTO getProductById(Integer id){return toDto(repository.findById(id).orElseThrow(()->new ResourceNotFoundException("Product not found with id: "+id)));}
 public ProductDTO updateProduct(Integer id, ProductDTO dto){
  Product existing=repository.findById(id).orElseThrow(()->new ResourceNotFoundException("Product not found with id: "+id));
  Product updated=toEntity(dto); existing.setProductName(updated.getProductName()); existing.setCategory(updated.getCategory());
  existing.setPrice(updated.getPrice()); existing.setQuantity(updated.getQuantity()); return toDto(repository.save(existing));
 }
 public void deleteProduct(Integer id){if(!repository.existsById(id)) throw new ResourceNotFoundException("Product not found with id: "+id); repository.deleteById(id);}
 @Transactional(readOnly=true) public List<ProductDTO> getProductsByMinPrice(BigDecimal minPrice){
  if(minPrice==null || minPrice.compareTo(BigDecimal.ZERO)<0) throw new IllegalArgumentException("minPrice must be zero or greater");
  return convert(repository.findByPriceGreaterThanEqual(minPrice));
 }
 @Transactional(readOnly=true) public List<ProductDTO> getProductsByCategory(String category){
  if(category==null || category.isBlank()) throw new IllegalArgumentException("category is required");
  return convert(repository.findByCategoryIgnoreCase(category.trim()));
 }
 @Transactional(readOnly=true) public List<ProductDTO> getTopStockProducts(Integer limit){
  if(limit==null || limit<1 || limit>100) throw new IllegalArgumentException("limit must be between 1 and 100");
  return convert(repository.findTopNByOrderByQuantityDesc(PageRequest.of(0,limit)));
 }
}

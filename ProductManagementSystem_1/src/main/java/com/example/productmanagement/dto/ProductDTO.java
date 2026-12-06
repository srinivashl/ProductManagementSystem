package com.example.productmanagement.dto;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
public class ProductDTO {
 private Integer productId;
 @NotBlank @Size(max=100) private String productName;
 @NotBlank @Size(max=50) private String category;
 @NotNull @DecimalMin(value="0.00", inclusive=false) @Digits(integer=8, fraction=2) private BigDecimal price;
 @NotNull @PositiveOrZero private Integer quantity;
 private boolean lowStock;
 public ProductDTO() {}
 public Integer getProductId(){return productId;} public void setProductId(Integer v){productId=v;}
 public String getProductName(){return productName;} public void setProductName(String v){productName=v;}
 public String getCategory(){return category;} public void setCategory(String v){category=v;}
 public BigDecimal getPrice(){return price;} public void setPrice(BigDecimal v){price=v;}
 public Integer getQuantity(){return quantity;} public void setQuantity(Integer v){quantity=v;}
 public boolean isLowStock(){return lowStock;} public void setLowStock(boolean v){lowStock=v;}
}

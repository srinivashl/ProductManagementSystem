package com.example.productmanagement.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity
@Table(name = "Products")
public class Product {
 @Id @GeneratedValue(strategy = GenerationType.IDENTITY) @Column(name = "ProductID")
 private Integer productId;
 @Column(name = "ProductName", nullable = false, length = 100)
 private String productName;
 @Column(name = "Category", nullable = false, length = 50)
 private String category;
 @Column(name = "Price", nullable = false, precision = 10, scale = 2)
 private BigDecimal price;
 @Column(name = "Quantity", nullable = false)
 private Integer quantity;
 public Product() {}
 public Product(String productName, String category, BigDecimal price, Integer quantity) {
  this.productName=productName; this.category=category; this.price=price; this.quantity=quantity;
 }
 public Integer getProductId(){return productId;} public void setProductId(Integer v){this.productId=v;}
 public String getProductName(){return productName;} public void setProductName(String v){this.productName=v;}
 public String getCategory(){return category;} public void setCategory(String v){this.category=v;}
 public BigDecimal getPrice(){return price;} public void setPrice(BigDecimal v){this.price=v;}
 public Integer getQuantity(){return quantity;} public void setQuantity(Integer v){this.quantity=v;}
}

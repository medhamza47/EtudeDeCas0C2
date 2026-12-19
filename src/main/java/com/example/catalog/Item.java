package com.example.catalog;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity public class Item {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @Column(unique=true,nullable=false) public String sku;
 public String name;
 public BigDecimal price;
 public int stock;
 @ManyToOne @JoinColumn(name="category_id") public Category category;
 public java.time.Instant updatedAt=java.time.Instant.now();
}


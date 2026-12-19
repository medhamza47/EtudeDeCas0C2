package com.example.catalog;
import jakarta.persistence.*;
@Entity public class Category {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @Column(unique=true,nullable=false) public String code;
 public String name;
 public java.time.Instant updatedAt=java.time.Instant.now();
}


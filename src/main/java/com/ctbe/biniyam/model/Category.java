//package com.ctbe.biniyam.model;
//
//import com.ctbe.biniyam.model.Product;
//import jakarta.persistence.*;
//import lombok.AllArgsConstructor;
//import lombok.Builder;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//import org.hibernate.annotations.CreationTimestamp;
//
//import java.time.LocalDateTime;
//import java.util.ArrayList;
//import java.util.List;
//
//@Entity
//@Table(name = "categories")
//@Data
//@Builder
//@NoArgsConstructor
//@AllArgsConstructor
//public class Category {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//    @Column(nullable = false, unique = true, length = 100)
//    private String name;
//    @Column(columnDefinition = "TEXT")
//    private String description;
//    @CreationTimestamp
//    @Column(name = "created_at", nullable = false, updatable = false)
//    private LocalDateTime createdAt;
//    // Inverse side of the relationship — mappedBy points to the owning field
//    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL,
//            fetch = FetchType.LAZY, orphanRemoval = true)
//    @Builder.Default
//    private List<Product> products = new ArrayList<>();
//    // Convenience method — always sync both sides in the same session
//    public void addProduct(Product product) {
//        products.add(product);
//        product.setCategory(this);
//    }
//    public void removeProduct(Product product) {
//        products.remove(product);
//        product.setCategory(null);
//    }
//}
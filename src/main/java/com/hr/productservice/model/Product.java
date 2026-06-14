package com.hr.productservice.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "product_tb ")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String description;

    private Double price;

    private Integer quantity;

//    public Product(Long id, String name, String description, Double price, Integer quantity) {
//        this.id = id;
//        this.name = name;
//        this.description = description;
//        this.price = price;
//        this.quantity = quantity;
//    }
//
//    public Product() {
//    }
//
//    public Long getId() {
//        return id;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public String getDescription() {
//        return description;
//    }
//
//    public Double getPrice() {
//        return price;
//    }
//
//    public Integer getQuantity() {
//        return quantity;
//    }
//
//    public void setId(Long id) {
//        this.id = id;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public void setDescription(String description) {
//        this.description = description;
//    }
//
//    public void setPrice(Double price) {
//        this.price = price;
//    }
//
//    public void setQuantity(Integer quantity) {
//        this.quantity = quantity;
//    }
}

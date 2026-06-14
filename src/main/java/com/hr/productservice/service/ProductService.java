package com.hr.productservice.service;

import com.hr.productservice.model.Product;

import java.util.List;

public interface ProductService {
    Product addProduct(Product product);

    List<Product> getAllProducts();

    Product getProductByID(Long id);

    Product updateProduct(Product product);

   void deleteProduct(Long id);
}

package com.hr.productservice.service;

import com.hr.productservice.model.Product;
import com.hr.productservice.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    //    @Autowired
//    private ProductRepository productRepository;
//    -----------------------------------------------------
//    private ProductRepository productRepository;
//
//    public ProductServiceImpl(ProductRepository productRepository){
//        this.productRepository=productRepository;
//    }
//    -------------------------------------------------------
    private final ProductRepository productRepository;

    @Override
    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Product getProductByID(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found with id :" + id));
    }

    @Override
    public Product updateProduct(Product product) {
        Product existing = productRepository.findById(product.getId()).orElseThrow(() -> new RuntimeException("Product not found with id :" + product.getId()));

        existing.setName(product.getName());
        existing.setDescription(product.getDescription());
        existing.setPrice(product.getPrice());
        existing.setQuantity(product.getQuantity());

        productRepository.save(existing);

        return existing;
    }

    @Override
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}

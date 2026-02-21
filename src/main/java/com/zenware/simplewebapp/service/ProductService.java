package com.zenware.simplewebapp.service;

import com.zenware.simplewebapp.model.Product;
import com.zenware.simplewebapp.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    ProductRepo repo;

    // Here we have hardcoded the data. But not we are using Spring Data JPA
    // List<Product> products = new ArrayList<>(Arrays.asList(new Product(101, "iPhone", 90000),
    //         new Product(102, "Ear buds", 7000),
    //         new Product(103, "Pro link Charger", 3000)));

     public List<Product> getProducts(){
         return repo.findAll();
     }

     // GET one product by ID
     public Product getProductById(int productId) {
         return repo.findById(productId).orElse(new Product());
    }

    // Adding new product into list
    public void addProduct(Product product){
         repo.save(product);
    }

    // Updating an element
    public void updateProduct(Product product) {
         repo.save(product);
    }

    // Deleting an Element
    public void deleteProduct(int productId) {
        repo.deleteById(productId);
    }
}

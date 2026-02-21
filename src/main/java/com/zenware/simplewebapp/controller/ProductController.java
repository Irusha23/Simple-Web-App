package com.zenware.simplewebapp.controller;

import com.zenware.simplewebapp.model.Product;
import com.zenware.simplewebapp.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Control layer listen for requests, give responses and status code.
@RestController
public class ProductController {

    @Autowired
    ProductService service;

    @RequestMapping("/products")
    public List<Product> getProduct(){
        return service.getProducts(); // We are passing an obj list to server, but browser receives it in JSON format
                                      // This conversion is done by JACKSON library
    }

    // GET one product by ID
    @RequestMapping("products/{productId}")
    public Product getProductById(@PathVariable int productId){ // matching the variable
        return service.getProductById(productId);
    }

    // By default, the http methods are get methods
    // So, to add new objs we have to use POST methods
    @PostMapping("/products")
    public void addProduct(@RequestBody Product p){ // Request a body from client
        System.out.println(p);
        service.addProduct(p);
    }

    // Updating objs
    @PutMapping("/products")
    public void updateProduct(@RequestBody Product p){
        service.updateProduct(p);
    }

    // Delete a specific obj
    @DeleteMapping("/products/{productId}")
    public void deleteProduct(@PathVariable int productId){
        service.deleteProduct(productId);
    }
}

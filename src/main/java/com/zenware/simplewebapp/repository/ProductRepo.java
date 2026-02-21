package com.zenware.simplewebapp.repository;

import com.zenware.simplewebapp.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepo extends JpaRepository<Product, Integer> { // class name and primary key type
}

// We have not declared any method in this Repository, but We can do CRUD operations with the database
// That is the beauty of the Spring Data JPA

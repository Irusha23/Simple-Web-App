package com.zenware.simplewebapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data // Gives getters, setters, constructors and other necessary methods
@AllArgsConstructor
@ToString
@Entity
@NoArgsConstructor // If we want a class which we want to create a table, We have to use this annotation
// @Component is not used, cannot still figure out why. (@Components create beans. Beans create instances of classes in IoC container)
public class Product {

    @Id // Define the primary Key
    private int productId;
    private String productName;
    private int price;

}
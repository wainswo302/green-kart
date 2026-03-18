package com.greatlearningexample.green_kart.repository;

import com.greatlearningexample.green_kart.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

//@RestController
public interface ProductRepository extends JpaRepository<Product, Long> {

    //Query methods
    Optional<Product> findByName(String name);

    //@Query("Select * from Product where name = :name")
    //Product someCustomQuery(String name, String price);
}

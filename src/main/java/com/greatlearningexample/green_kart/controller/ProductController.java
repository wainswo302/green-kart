package com.greatlearningexample.green_kart.controller;

import com.greatlearningexample.green_kart.entity.Product;
import com.greatlearningexample.green_kart.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {

    @Autowired
    private ProductRepository productRepository;

    @GetMapping("/products/all")
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @PostMapping("/products")
    public Product addProduct(@RequestBody Product product) {
        return productRepository.save(product);
    }

    @GetMapping("/products/id/{id}")
    public ResponseEntity<?> searchProduct(@PathVariable Long id) {
//       Optional<Product> product = productRepository.findById(id);
//        if (product.isPresent()){
//            return ResponseEntity.ok(product.get());
//        }
        return productRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    //Get - Getting the resource
    //Post - Add new resource
    //Patch - Update existing resource
    //Put - Replace existing resource
    //Delete - Delete a resource

//    @PatchMapping("/products/{id}")
//    public Product updateProduct(@PathVariable Long id, @RequestBody Product product){
//        //Validate if product exists before updating.
//        return productRepository.save(product);
//    }
    @PatchMapping("/products/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product product) {
        return productRepository.findById(id)
                .map(existing -> {
                    existing.setName(product.getName());
                    existing.setPrice(product.getPrice());
                    return ResponseEntity.ok(productRepository.save(existing));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/products/{id}")
    public void delete(@PathVariable Long id){
        productRepository.deleteById(id);
    }
    @GetMapping("/products/{name}")
    public ResponseEntity<Product> searchByName(@RequestParam String name){
       return productRepository.findByName(name)
               .map(ResponseEntity::ok)
               .orElse(ResponseEntity.notFound().build());
    }
}

package com.reste.ipa.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.reste.ipa.Entities.Product;
import com.reste.ipa.repository.ProductRepository;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;





@RestController
public class ProductController {
    @Autowired
    ProductRepository repository;


  @GetMapping("/products/")
  
 public List<Product> getProducts(){
    return repository.findAll();
 }
 @GetMapping("/products/{id}")
 public Product getProduct(@PathVariable("id") int id) {
     return repository.findById(id).get();
 }

 @PostMapping("/products/")
 public Product createProduct(@RequestBody Product product) {
        
     return repository.save(product);
 }

 
 @PutMapping("products/")
 public Product updateProduct( @RequestBody Product product) {
     
     
     return repository.save(product);
 }

 @DeleteMapping("/products/{id}")
 public void deleteProduct(@PathVariable("id") int id){
    repository.deleteById(id);
 }
 

    
}

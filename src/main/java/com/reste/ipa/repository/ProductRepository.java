package com.reste.ipa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.reste.ipa.Entities.Product;

public interface ProductRepository extends JpaRepository< Product , Integer> {

    

    
}

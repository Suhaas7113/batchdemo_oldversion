package com.example.batchdemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.batchdemo.model.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Integer>{
    
}

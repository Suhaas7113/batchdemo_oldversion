package com.example.batchdemo.configuration;

import org.springframework.batch.item.ItemProcessor;
import org.springframework.lang.NonNull;

import com.example.batchdemo.model.Customer;

public class CustomerProcessor implements  ItemProcessor<Customer, Customer>{

    @Override
    public Customer process(@NonNull Customer customer) throws Exception {
        return customer;
    }
    
}

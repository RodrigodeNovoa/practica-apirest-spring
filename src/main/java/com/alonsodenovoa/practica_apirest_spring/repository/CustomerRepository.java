package com.alonsodenovoa.practica_apirest_spring.repository;

import com.alonsodenovoa.practica_apirest_spring.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, String>{
    

}

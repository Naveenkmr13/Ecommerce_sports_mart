package com.Naveen.Sportsmart.JavaSpringboot.repository;


import com.Naveen.Sportsmart.JavaSpringboot.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepo extends JpaRepository<Order, Long> {
}

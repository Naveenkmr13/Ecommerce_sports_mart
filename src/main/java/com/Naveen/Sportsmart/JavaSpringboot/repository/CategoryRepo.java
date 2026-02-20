package com.Naveen.Sportsmart.JavaSpringboot.repository;


import com.Naveen.Sportsmart.JavaSpringboot.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepo extends JpaRepository<Category, Long> {
}

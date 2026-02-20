package com.Naveen.Sportsmart.JavaSpringboot.repository;


import com.Naveen.Sportsmart.JavaSpringboot.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepo extends JpaRepository<Address, Long> {
}

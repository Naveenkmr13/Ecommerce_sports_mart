package com.Naveen.Sportsmart.JavaSpringboot.service.interf;


import com.Naveen.Sportsmart.JavaSpringboot.dto.AddressDto;
import com.Naveen.Sportsmart.JavaSpringboot.dto.Response;

public interface AddressService {
    Response saveAndUpdateAddress(AddressDto addressDto);
}

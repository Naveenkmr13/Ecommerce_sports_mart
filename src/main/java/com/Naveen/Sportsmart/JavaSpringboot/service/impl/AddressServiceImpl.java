package com.Naveen.Sportsmart.JavaSpringboot.service.impl;

import com.Naveen.Sportsmart.JavaSpringboot.dto.AddressDto;
import com.Naveen.Sportsmart.JavaSpringboot.dto.Response;
import com.Naveen.Sportsmart.JavaSpringboot.entity.Address;
import com.Naveen.Sportsmart.JavaSpringboot.entity.User;
import com.Naveen.Sportsmart.JavaSpringboot.repository.AddressRepo;
import com.Naveen.Sportsmart.JavaSpringboot.service.interf.AddressService;
import com.Naveen.Sportsmart.JavaSpringboot.service.interf.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AddressServiceImpl implements AddressService {

    private final AddressRepo addressRepo;
    private final UserService userService;


    @Override
    public Response saveAndUpdateAddress(AddressDto addressDto) {
        User user = userService.getLoginUser();
        Address address = user.getAddress();

        if (address == null){
            address = new Address();
            address.setUser(user);
        }
        if (addressDto.getStreet() != null) address.setStreet(addressDto.getStreet());
        if (addressDto.getCity() != null) address.setCity(addressDto.getCity());
        if (addressDto.getState() != null) address.setState(addressDto.getState());
        if (addressDto.getZipCode() != null) address.setZipCode(addressDto.getZipCode());
        if (addressDto.getCountry() != null) address.setCountry(addressDto.getCountry());

        addressRepo.save(address);

        String message = (user.getAddress() == null) ? "Address successfully created" : "Address successfully updated";
        return Response.builder()
                .status(200)
                .message(message)
                .build();
    }
}

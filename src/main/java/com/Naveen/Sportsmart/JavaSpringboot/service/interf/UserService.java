package com.Naveen.Sportsmart.JavaSpringboot.service.interf;

import com.Naveen.Sportsmart.JavaSpringboot.dto.LoginRequest;
import com.Naveen.Sportsmart.JavaSpringboot.dto.Response;
import com.Naveen.Sportsmart.JavaSpringboot.dto.UserDto;
import com.Naveen.Sportsmart.JavaSpringboot.entity.User;

public interface UserService {
    Response registerUser(UserDto registrationRequest);
    Response loginUser(LoginRequest loginRequest);
    Response getAllUsers();
    User getLoginUser();
    Response getUserInfoAndOrderHistory();
}

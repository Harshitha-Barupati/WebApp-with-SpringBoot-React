package com.example.WebApp.service.interf;


import com.example.WebApp.dto.LoginRequest;
import com.example.WebApp.dto.Response;
import com.example.WebApp.dto.UserDto;
import com.example.WebApp.entity.User;

public interface UserService {
    Response registerUser(UserDto registrationRequest);
    Response loginUser(LoginRequest loginRequest);
    Response getAllUsers();
    User getLoginUser();
    Response getUserInfoAndOrderHistory();
}

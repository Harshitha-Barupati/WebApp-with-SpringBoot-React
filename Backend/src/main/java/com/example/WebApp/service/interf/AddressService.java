package com.example.WebApp.service.interf;


import com.example.WebApp.dto.AddressDto;
import com.example.WebApp.dto.Response;

public interface AddressService {
    Response saveAndUpdateAddress(AddressDto addressDto);
}

package com.example.RentVideo.Advanced.dto;

import com.example.RentVideo.Advanced.entity.Role;
import lombok.Data;

@Data
public class RegisterRequest {
    private String email;
    private String password;
    private String firstName;
    private String lastName;
    private Role role;
}
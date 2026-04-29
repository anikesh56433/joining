package com.backend.day2.dto;

import lombok.Data;

@Data
public class LoginRequest {

    private String usernameOrEmail;
    private String password;
}

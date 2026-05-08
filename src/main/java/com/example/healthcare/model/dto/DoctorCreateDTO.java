package com.example.healthcare.model.dto;

import lombok.Data;

@Data
public class DoctorCreateDTO {
    private String fullName;
    private String gender;
    private String email;
    private String phone;
    private String username;
    private String password;
}
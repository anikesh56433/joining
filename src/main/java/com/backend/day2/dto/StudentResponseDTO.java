package com.backend.day2.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class StudentResponseDTO {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private String course;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

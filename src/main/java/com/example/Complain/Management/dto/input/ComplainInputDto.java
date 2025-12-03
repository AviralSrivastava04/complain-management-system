package com.example.Complain.Management.dto.input;

import jakarta.persistence.Column;
import lombok.Data;

@Data
public class ComplainInputDto {
    private String username;
    private String email;
    private String address;
    private Long mobile;
    private String complain;
}

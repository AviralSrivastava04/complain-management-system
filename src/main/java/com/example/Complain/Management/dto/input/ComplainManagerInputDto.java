package com.example.Complain.Management.dto.input;

import jakarta.persistence.Column;
import lombok.Data;

@Data
public class ComplainManagerInputDto {
    private String username;
    private String email;
    private Long mobile;
}

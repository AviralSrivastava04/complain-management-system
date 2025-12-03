package com.example.Complain.Management.dto.output;

import com.example.Complain.Management.enitity.ComplainManager;
import com.example.Complain.Management.enums.ComplainStatus;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ComplainOutputDto {
    private String username;
    private String email;
    private String address;
    private Long mobile;
    private  String complain;
    private String response;
    private Long ComplainNumber;
    private LocalDate complainDate;
    private ComplainStatus status;
    private ComplainManager complainManager;
}

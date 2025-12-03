package com.example.Complain.Management.dto.output;

import com.example.Complain.Management.enitity.Complain;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
public class ComplainManagerOutputDto {
    private Long id;
    private String username;
    private String email;
    private Long mobile;
    private List<Complain> complain;
}

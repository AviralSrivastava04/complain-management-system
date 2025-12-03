package com.example.Complain.Management.enitity;

import com.example.Complain.Management.enums.ComplainStatus;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class ComplainManager {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String username;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private Long mobile;

    @OneToMany(mappedBy = "ComplainManager")
    private List<Complain> complain;

}

package com.example.Complain.Management.enitity;

import com.example.Complain.Management.enums.ComplainStatus;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
public class Complain {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String username;

    private String email;

    @Column(nullable = false)
    private String address;

    @Column(nullable = false)
    private Long mobile;

    @Column(nullable = false)
    private String complain;

    private String response;

    @Column(unique = true, nullable = false)
    private Long complainNumber;

    @Column(nullable = false)
    private LocalDate complainDate;

    @Enumerated(EnumType.STRING)
    private ComplainStatus status;

    @OneToOne
    @JoinColumn(name = "complain_manager_id")
    private ComplainManager complainManager;
}

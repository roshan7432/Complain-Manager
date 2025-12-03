package com.example.Customer.Complain.Handler.entity;

import com.example.Customer.Complain.Handler.enums.ComplainStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
public class Complain
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false)
    private String username;

    @Column(nullable = false)
    private String mobile;

    private String email;

    @Column(nullable = false)
    private String address;

    @Column(nullable = false)
    private String complain;

    @Column(unique = true,nullable = false)
    private String complainNumber;

    private LocalDate complainDate;
    private String response;
    @Enumerated(EnumType.STRING)
    private ComplainStatus status;

    @OneToOne
    @JoinColumn(name="complain_manager-id")
    private ComplainManager complainManager;

}

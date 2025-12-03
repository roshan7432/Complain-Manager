package com.example.Customer.Complain.Handler.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;
@Data
@Entity
public class ComplainManager
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String username;
    private String mobile;
    private String email;
    @OneToMany(mappedBy = "ComplainManager")
    private List<Complain> complain;

}

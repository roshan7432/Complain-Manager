package com.example.Customer.Complain.Handler.dto.output;

import com.example.Customer.Complain.Handler.entity.ComplainManager;
import com.example.Customer.Complain.Handler.enums.ComplainStatus;
import jakarta.persistence.*;

import java.time.LocalDate;

public class ComplainOutputDto
{
    private Long id;

    private String username;

    private String mobile;

    private String email;

    private String address;

    private String complain;

    private String complainNumber;

    private LocalDate complainDate;
    private String response;

    private ComplainStatus status;

    private ComplainManager complainManager;
}

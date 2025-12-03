package com.example.Customer.Complain.Handler.dto.input;

import jakarta.persistence.Column;
import lombok.Data;

@Data
public class ComplainInputDto
{
    private String username;
    private String mobile;
    private String email;
    private String address;
    private String complain;
}

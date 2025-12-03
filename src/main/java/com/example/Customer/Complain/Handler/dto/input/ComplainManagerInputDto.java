package com.example.Customer.Complain.Handler.dto.input;

import com.example.Customer.Complain.Handler.entity.Complain;
import jakarta.persistence.OneToMany;
import lombok.Data;

import java.util.List;
@Data
public class ComplainManagerInputDto
{
    private String username;
    private String mobile;
    private String email;
}

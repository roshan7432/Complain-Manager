package com.example.Customer.Complain.Handler.dto.output;

import com.example.Customer.Complain.Handler.entity.Complain;
import lombok.Data;

import java.util.List;
@Data
public class ComplainManagerOutputDto
{
    private Long id;
    private String username;
    private String mobile;
    private String email;
    private List<Complain> complain;
}

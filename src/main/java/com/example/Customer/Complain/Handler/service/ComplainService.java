package com.example.Customer.Complain.Handler.service;

import com.example.Customer.Complain.Handler.repository.ComplainRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ComplainService
{
    @Autowired
    private ComplainRepo complainRepo;


}

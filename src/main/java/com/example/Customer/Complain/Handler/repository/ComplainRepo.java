package com.example.Customer.Complain.Handler.repository;

import com.example.Customer.Complain.Handler.entity.Complain;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ComplainRepo extends JpaRepository<Complain,Long> {
}

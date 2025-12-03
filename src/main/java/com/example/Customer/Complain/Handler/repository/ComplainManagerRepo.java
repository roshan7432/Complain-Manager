package com.example.Customer.Complain.Handler.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ComplainManagerRepo extends JpaRepository<ComplainManagerRepo,Long>
{

}

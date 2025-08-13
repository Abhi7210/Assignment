package com.abhishek.main.dto;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abhishek.main.entity.LoanDetails;

public interface LoanDto extends JpaRepository<LoanDetails, Long> {

}

package com.abhishek.main.dto;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abhishek.main.entity.EmiDetails;

public interface EmiDto extends JpaRepository<EmiDetails, Long> {

}

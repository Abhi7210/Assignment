package com.abhishek.main.entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

@Entity
@Table(name="LOAN_DETAILS")
public class LoanDetails {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "seq_loan")
	@SequenceGenerator(name = "seq_loan",sequenceName = "SEQ_LOAN",allocationSize = 1)
	@Column(name="ID")
	private Long id;
	
	@Column(name="LOAN_ACNT_NO")
	private String loanAccountNumber;
	
	@Transient
	private List<EmiDetails> emiDetails;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	
	public String getLoanAccountNumber() {
		return loanAccountNumber;
	}

	public void setLoanAccountNumber(String loanAccountNumber) {
		this.loanAccountNumber = loanAccountNumber;
	}

	public List<EmiDetails> getEmiDetails() {
		return emiDetails;
	}

	public void setEmiDetails(List<EmiDetails> emiDetails) {
		this.emiDetails = emiDetails;
	}
	
	

}

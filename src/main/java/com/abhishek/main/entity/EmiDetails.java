package com.abhishek.main.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name="EMI_DETAILS")
public class EmiDetails {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "seq_emi")
	@SequenceGenerator(name = "seq_emi",sequenceName = "SEQ_EMI" , allocationSize = 1)
	@Column(name="ID")
	private Long id;
	
	@Column(name="MONTH")
	private String month;
	
	@Column(name="EMI_AMNT")
	private int emiAmount;
	
	@Column(name="PAID_STS")
	private boolean paidStatus;
	
	@Column(name="DUE_STS")
	private boolean dueStatus;
	
	@Column(name="LOAN_ID")
	private String loanId;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	public int getEmiAmount() {
		return emiAmount;
	}

	public void setEmiAmount(int emiAmount) {
		this.emiAmount = emiAmount;
	}

	public boolean isPaidStatus() {
		return paidStatus;
	}

	public void setPaidStatus(boolean paidStatus) {
		this.paidStatus = paidStatus;
	}

	public boolean isDueStatus() {
		return dueStatus;
	}

	public void setDueStatus(boolean dueStatus) {
		this.dueStatus = dueStatus;
	}

	public String getLoanId() {
		return loanId;
	}

	public void setLoanId(String loanId) {
		this.loanId = loanId;
	}

		

}

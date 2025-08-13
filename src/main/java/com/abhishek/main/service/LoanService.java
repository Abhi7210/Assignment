package com.abhishek.main.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.abhishek.main.dto.EmiDto;
import com.abhishek.main.dto.LoanDto;
import com.abhishek.main.entity.EmiDetails;
import com.abhishek.main.entity.LoanDetails;
import com.abhishek.main.model.Response;

@Service
public class LoanService {
	
	private static final Logger logger = LoggerFactory.getLogger(LoanService.class);
	
	@Autowired
	LoanDto loanDto;
	
	@Autowired
	EmiDto emiDto;
	
	@Autowired
	RestTemplate restTemplate;
	
	
	public Response fetched(String loanId) {
		
		Response response = new Response();
		
		LoanDetails loanSave = new LoanDetails();
		
		String url = "http://demo9993930.mockable.io/loanaccount/" + loanId;
		LoanDetails loan = restTemplate.getForObject(url, LoanDetails.class);
		logger.info("Succesfully fetched the data from external {} url",url);
		
		loanSave.setLoanAccountNumber(loan.getLoanAccountNumber());
		loanDto.save(loanSave);
		logger.info("Loan Details save for id {}",loanId);
		
		for(EmiDetails emi:loan.getEmiDetails()) {
			EmiDetails emiSave = new EmiDetails();
			emiSave.setMonth(emi.getMonth());
			emiSave.setEmiAmount(emi.getEmiAmount());
			emiSave.setPaidStatus(emi.isPaidStatus());
			emiSave.setDueStatus(emi.isDueStatus());
			emiSave.setLoanId(loan.getLoanAccountNumber());
			
			if(!emi.isPaidStatus()) {
				response.setLoanAcntNo(loan.getLoanAccountNumber());
				response.setDueDate(emi.getMonth());
				response.setEmiAmnt(emi.getEmiAmount());
			}
			
			emiDto.save(emiSave);
			
		}
		
		return response;
		
		
	}

}

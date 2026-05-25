package com.krishna9787.loans.service.impl;

import java.util.Optional;
import java.util.Random;

import org.springframework.stereotype.Service;

import com.krishna9787.loans.constants.LoansConstants;
import com.krishna9787.loans.dto.LoansDto;
import com.krishna9787.loans.entity.Loans;
import com.krishna9787.loans.exceptions.LoanAlreadyExistsException;
import com.krishna9787.loans.exceptions.ResourceNotFoundException;
import com.krishna9787.loans.mapper.LoansMapper;
import com.krishna9787.loans.repository.LoansResository;
import com.krishna9787.loans.service.ILoansService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class LoansServiceImpl implements ILoansService {

    LoansResository loansRepo;

    @Override
    public void createLoan(String mobileNumber) {
        Optional<Loans> loans = loansRepo.findByMobileNumber(mobileNumber);

        if (loans.isPresent()) {
            throw new LoanAlreadyExistsException(mobileNumber);
        }
        loansRepo.save(createNewLoan(mobileNumber));
    }

    private Loans createNewLoan(String mobileNumber) {
        Loans newLoan = new Loans();
        long randomNumber = 100000000000L + new Random().nextInt(900000000);
        newLoan.setLoanNumber(Long.toString(randomNumber));
        newLoan.setMobileNumber(mobileNumber);
        newLoan.setLoanType(LoansConstants.HOME_LOAN);
        newLoan.setTotalLoan(LoansConstants.NEW_LOAN_LIMIT);
        newLoan.setAmountPaid(0);
        newLoan.setOutstandingAmount(LoansConstants.NEW_LOAN_LIMIT);

        return newLoan;
    }

    @Override
    public LoansDto fetchLoan(String mobileNumber) {
        Loans loans = loansRepo.findByMobileNumber(mobileNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Loan", "Mobile Number", mobileNumber));

        return LoansMapper.mapToLoansDto(loans, new LoansDto());
    }

    @Override
    public boolean updateLoan(LoansDto loansDto) {
        Loans loans = loansRepo.findByMobileNumber(loansDto.getMobileNumber())
                .orElseThrow(() -> new ResourceNotFoundException("Loan", "Mobile Number", loansDto.getLoanNumber()));

        loansRepo.save(loans);
        return true;
    }

    @Override
    public boolean deleteLoan(String mobileNumber) {
        Loans loans = loansRepo.findByMobileNumber(mobileNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Loan", "Mobile Number", mobileNumber));

        loansRepo.deleteById(loans.getLoanId());
        return true;
    }

}

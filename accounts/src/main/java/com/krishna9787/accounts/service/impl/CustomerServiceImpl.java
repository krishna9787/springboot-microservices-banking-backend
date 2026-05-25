package com.krishna9787.accounts.service.impl;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.krishna9787.accounts.dto.AccountsDto;
import com.krishna9787.accounts.dto.CardsDto;
import com.krishna9787.accounts.dto.CustomerDetailsDto;
import com.krishna9787.accounts.dto.LoansDto;
import com.krishna9787.accounts.entity.Accounts;
import com.krishna9787.accounts.entity.Customer;
import com.krishna9787.accounts.exception.ResourceNotFoundException;
import com.krishna9787.accounts.mapper.AccountsMapper;
import com.krishna9787.accounts.mapper.CustomerMapper;
import com.krishna9787.accounts.repository.AccountsRepository;
import com.krishna9787.accounts.repository.CustomerRepository;
import com.krishna9787.accounts.service.ICustomerService;
import com.krishna9787.accounts.service.client.CardsFeignClient;
import com.krishna9787.accounts.service.client.LoansFeignClient;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class CustomerServiceImpl implements ICustomerService {

        private AccountsRepository accountsRepository;
        private CustomerRepository customerRepository;
        private CardsFeignClient cardsFeignClient;
        private LoansFeignClient loansFeignClient;

        @Override
        public CustomerDetailsDto fetchCustomerDetailsDto(String mobileNumber, String correlationId) {
                Customer customer = customerRepository.findByMobileNumber(mobileNumber)
                                .orElseThrow(
                                                () -> new ResourceNotFoundException("Customer", "mobileNumber",
                                                                mobileNumber));

                Accounts accounts = accountsRepository.findByCustomerId(customer.getCustomerId())
                                .orElseThrow(() -> new ResourceNotFoundException("Account", "customer Id",
                                                customer.getCustomerId().toString()));

                CustomerDetailsDto customerDetailsDto = CustomerMapper.mapToCustomerDetailsDto(customer,
                                new CustomerDetailsDto());
                customerDetailsDto.setAccountsDto(AccountsMapper.mapToAccountsDto(accounts, new AccountsDto()));

                ResponseEntity<CardsDto> cardsDtoResponseEntity = cardsFeignClient.fetchCard(correlationId,
                                mobileNumber);

                if (null != cardsDtoResponseEntity) {
                        customerDetailsDto.setCardsDto(cardsDtoResponseEntity.getBody());
                }

                // Invoke the Feign methods to retrieve Cards and Loans information
                ResponseEntity<LoansDto> loansDtoResponseEntity = loansFeignClient.fetchLoanDetail(correlationId,
                                mobileNumber);
                if (null != loansDtoResponseEntity) {
                        customerDetailsDto.setLoansDto(loansDtoResponseEntity.getBody());
                }

                return customerDetailsDto;
        }

}

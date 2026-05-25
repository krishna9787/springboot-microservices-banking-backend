package com.krishna9787.accounts.service;

import com.krishna9787.accounts.dto.CustomerDetailsDto;

public interface ICustomerService {

    CustomerDetailsDto fetchCustomerDetailsDto(String mobileNumber, String fetchCustomerDetailsDto);
}

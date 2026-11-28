package com.zidio.service;

import com.zidio.dto.request.CustomerRequest;
import com.zidio.dto.response.CustomerResponse;
import com.zidio.entity.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CustomerService {
    CustomerResponse createCustomer(CustomerRequest request);
//    Page<CustomerResponse> getAllCustomers(Pageable pageable);
    List<CustomerResponse> getAllCustomers();
    CustomerResponse getCustomerById(Long id);
    CustomerResponse updateCustomer(Long id, CustomerRequest customer);
    CustomerResponse deleteCustomer(Long id);
}

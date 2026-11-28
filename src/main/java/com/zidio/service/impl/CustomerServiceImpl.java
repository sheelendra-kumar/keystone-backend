package com.zidio.service.impl;

import com.zidio.dto.request.CustomerRequest;
import com.zidio.dto.response.CustomerResponse;
import com.zidio.entity.Customer;
import com.zidio.exception.CustomerNotFoundException;
import com.zidio.repository.CustomerRepository;
import com.zidio.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    @Override
    public CustomerResponse createCustomer(CustomerRequest request) {
        Customer customer = new Customer();

        customer.setName(request.getName());
        customer.setEmail(request.getEmail());
        customer.setPhone(request.getPhone());
        customer.setAddress(request.getAddress());
        customer.setCity(request.getCity());
        customer.setState(request.getState());
        customer.setPostalCode(request.getPostalCode());
        customer.setCountry(request.getCountry());
        customer.setCreatedAt(OffsetDateTime.now());
        customer.setUpdatedAt(OffsetDateTime.now());
        customerRepository.save(customer);
        return mapToResponse(customer);
    }

    @Override
    public List<CustomerResponse> getAllCustomers(){
        return customerRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }
//    @Override
//    public Page<CustomerResponse> getAllCustomers(Pageable pageable) {
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
//                .withZone(ZoneOffset.UTC);
//        return customerRepository.findAll(pageable)
//                .map(customer -> CustomerResponse.builder()
//                        .id(customer.getId())
//                        .name(customer.getName())
//                        .email(customer.getEmail())
//                        .phone(customer.getPhone())
//                        .address(customer.getAddress())
//                        .city(customer.getCity())
//                        .state(customer.getState())
//                        .postalCode(customer.getPostalCode())
//                        .country(customer.getCountry())
//                        .createdAt(formatter.format(customer.getCreatedAt()))
//                        .updatedAt(formatter.format(customer.getUpdatedAt()))
//                        .build());
//
//    }

    @Override
    public CustomerResponse getCustomerById(Long id) {
        Customer customer =  customerRepository.findById(id).orElseThrow(()-> new CustomerNotFoundException("Customer Not Found with Id : "+id));
       return mapToResponse(customer);
    }

    @Override
    public CustomerResponse updateCustomer(Long id, CustomerRequest customer) {
        Customer existingCustomer = customerRepository.findById(id).orElseThrow(()->new CustomerNotFoundException("Customer not found with id :"+id));

        existingCustomer.setName(customer.getName());
        existingCustomer.setEmail(customer.getEmail());
        existingCustomer.setPhone(customer.getPhone());
        existingCustomer.setAddress(customer.getAddress());
        existingCustomer.setCity(customer.getCity());
        existingCustomer.setState(customer.getState());
        existingCustomer.setPostalCode(customer.getPostalCode());
        existingCustomer.setCountry(customer.getCountry());

        existingCustomer.setUpdatedAt(OffsetDateTime.now());
        Customer updatedCustomer = customerRepository.save(existingCustomer);

        return mapToResponse(updatedCustomer);
    }

    @Override
    public CustomerResponse deleteCustomer(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException("Customer Not Found with Id : " + id));
        customerRepository.delete(customer);

        return mapToResponse(customer);
    }


    private CustomerResponse mapToResponse(Customer customer) {
        return CustomerResponse.builder()
                .id(customer.getId())
                .name(customer.getName())
                .email(customer.getEmail())
                .phone(customer.getPhone())
                .address(customer.getAddress())
                .city(customer.getCity())
                .state(customer.getState())
                .postalCode(customer.getPostalCode())
                .country(customer.getCountry())
                .createdAt(customer.getCreatedAt() != null
                        ? customer.getCreatedAt().toString() : null)
                .updatedAt(customer.getUpdatedAt() != null
                        ? customer.getUpdatedAt().toString() : null)
                .build();
    }
}

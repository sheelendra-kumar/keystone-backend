package com.zidio.controller;

import com.zidio.constants.CustomerConstants;
import com.zidio.dto.ApiResponse;
import com.zidio.dto.request.CustomerRequest;
import com.zidio.dto.response.CustomerResponse;
import com.zidio.dto.ErrorResponse;
import com.zidio.entity.Customer;
import com.zidio.service.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.OffsetDateTime;
import java.util.List;
@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class CustomerController {
    private final CustomerService customerService;

    // Create customer
    @PostMapping("/create")
    @PreAuthorize("hasAuthority('CREATE_CUSTOMER')")
    public ResponseEntity<ApiResponse<CustomerResponse>> createCustomer(@Valid @RequestBody CustomerRequest request) {
        CustomerResponse customer = customerService.createCustomer(request);

        ApiResponse<CustomerResponse> response = new ApiResponse<>(
                true,
                HttpStatus.CREATED.value(),
                CustomerConstants.CUSTOMER_CREATED,
                customer,
                OffsetDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    //    @GetMapping("/getAllCustomers")
//// @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'DISPATCHER', 'TECHNICIAN')")
//    @PreAuthorize("hasAuthority('VIEW_CUSTOMER')")
//    public ResponseEntity<ApiResponse<Page<CustomerResponse>>> getAllCustomers(
//            @RequestParam(defaultValue = "0") int page,
//            @RequestParam(defaultValue = "10") int size) {
//        Pageable pageable = PageRequest.of(page, size);
//        Page<CustomerResponse> customer = customerService.getAllCustomers(pageable);
//        ApiResponse<Page<CustomerResponse>> response = new ApiResponse<>(
//                true,
//                HttpStatus.OK.value(),
//                CustomerConstants.CUSTOMER_FETCHED_ALL,
//                customer,
//                OffsetDateTime.now()
//        );
//        return ResponseEntity.ok(response);
//    }


    // Get all customers
    @GetMapping("/getAllCustomers")
    @PreAuthorize("hasAuthority('VIEW_CUSTOMER')")
    public ResponseEntity<ApiResponse<List<CustomerResponse>>> getAllCustomers() {
        List<CustomerResponse> customers = customerService.getAllCustomers();

        ApiResponse<List<CustomerResponse>> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                CustomerConstants.CUSTOMER_FETCHED_ALL,
                customers,
                OffsetDateTime.now()
        );

        return ResponseEntity.ok(response);
    }

    // Get customer by ID
    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('VIEW_CUSTOMER')")
    public ResponseEntity<ApiResponse<CustomerResponse>> getCustomerById(@PathVariable Long id) {
        CustomerResponse customer = customerService.getCustomerById(id);

        ApiResponse<CustomerResponse> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                CustomerConstants.CUSTOMER_DETAILS_FETCHED,
                customer,
                OffsetDateTime.now()
        );

        return ResponseEntity.ok(response);
    }

    // Update customer
    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('UPDATE_CUSTOMER')")
    public ResponseEntity<ApiResponse<CustomerResponse>> updateCustomer(@PathVariable Long id, @Valid @RequestBody CustomerRequest request) {
        CustomerResponse customer = customerService.updateCustomer(id, request);

        ApiResponse<CustomerResponse> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                CustomerConstants.CUSTOMER_UPDATED,
                customer,
                OffsetDateTime.now()
        );

        return ResponseEntity.ok(response);
    }

    // Delete customer
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('DELETE_CUSTOMER')")
    public ResponseEntity<ApiResponse<CustomerResponse>> deleteCustomer(@PathVariable Long id) {
        CustomerResponse customer = customerService.deleteCustomer(id);

        ApiResponse<CustomerResponse> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                CustomerConstants.CUSTOMER_DELETED,
                customer,
                OffsetDateTime.now()
        );

        return ResponseEntity.ok(response);
    }
}
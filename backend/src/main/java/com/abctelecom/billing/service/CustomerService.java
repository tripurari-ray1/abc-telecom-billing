package com.abctelecom.billing.service;

import com.abctelecom.billing.dto.CreateCustomerRequest;
import com.abctelecom.billing.dto.CustomerResponse;
import com.abctelecom.billing.entity.Customer;
import com.abctelecom.billing.entity.User;
import com.abctelecom.billing.exception.ApplicationException;
import com.abctelecom.billing.repository.CustomerRepository;
import com.abctelecom.billing.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Service for customer management operations.
 */
@Slf4j
@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private UserRepository userRepository;

    /**
     * Create a new customer.
     */
    @Transactional
    public CustomerResponse createCustomer(CreateCustomerRequest request, Long userId) {
        log.info("Creating new customer for user: {}", userId);

        User user = userRepository.findById(userId)
            .orElseThrow(() -> new ApplicationException("User not found", "USER_NOT_FOUND", 404));

        // Generate unique account number
        String accountNumber = "ACC-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        Customer customer = Customer.builder()
            .accountNumber(accountNumber)
            .user(user)
            .firstName(request.getFirstName())
            .lastName(request.getLastName())
            .email(request.getEmail())
            .phoneNumber(request.getPhoneNumber())
            .nationalId(request.getNationalId())
            .billingAddress(request.getBillingAddress())
            .city(request.getCity())
            .country(request.getCountry())
            .postalCode(request.getPostalCode())
            .registrationDate(LocalDate.now())
            .status(Customer.CustomerStatus.ACTIVE)
            .billingCycleDay(request.getBillingCycleDay() != null ? request.getBillingCycleDay() : 1)
            .paymentMethod(request.getPaymentMethod())
            .build();

        customer = customerRepository.save(customer);
        log.info("Customer created successfully: {}", customer.getId());
        return convertToResponse(customer);
    }

    /**
     * Get customer by id.
     */
    public CustomerResponse getCustomerById(Long id) {
        log.info("Fetching customer with id: {}", id);
        Customer customer = customerRepository.findById(id)
            .orElseThrow(() -> new ApplicationException("Customer not found", "CUSTOMER_NOT_FOUND", 404));
        return convertToResponse(customer);
    }

    /**
     * Get customer by account number.
     */
    public CustomerResponse getCustomerByAccountNumber(String accountNumber) {
        log.info("Fetching customer with account number: {}", accountNumber);
        Customer customer = customerRepository.findByAccountNumber(accountNumber)
            .orElseThrow(() -> new ApplicationException("Customer not found", "CUSTOMER_NOT_FOUND", 404));
        return convertToResponse(customer);
    }

    /**
     * Get all customers.
     */
    public List<CustomerResponse> getAllCustomers() {
        log.info("Fetching all customers");
        return customerRepository.findAll().stream()
            .map(this::convertToResponse)
            .collect(Collectors.toList());
    }

    /**
     * Update customer.
     */
    @Transactional
    public CustomerResponse updateCustomer(Long id, CreateCustomerRequest request) {
        log.info("Updating customer with id: {}", id);
        Customer customer = customerRepository.findById(id)
            .orElseThrow(() -> new ApplicationException("Customer not found", "CUSTOMER_NOT_FOUND", 404));

        customer.setFirstName(request.getFirstName());
        customer.setLastName(request.getLastName());
        customer.setEmail(request.getEmail());
        customer.setPhoneNumber(request.getPhoneNumber());
        customer.setNationalId(request.getNationalId());
        customer.setBillingAddress(request.getBillingAddress());
        customer.setCity(request.getCity());
        customer.setCountry(request.getCountry());
        customer.setPostalCode(request.getPostalCode());
        customer.setBillingCycleDay(request.getBillingCycleDay());
        customer.setPaymentMethod(request.getPaymentMethod());

        customer = customerRepository.save(customer);
        log.info("Customer updated successfully: {}", id);
        return convertToResponse(customer);
    }

    /**
     * Get customer by user id.
     */
    public CustomerResponse getCustomerByUserId(Long userId) {
        log.info("Fetching customer for user: {}", userId);
        Customer customer = customerRepository.findByUserId(userId)
            .orElseThrow(() -> new ApplicationException("Customer not found", "CUSTOMER_NOT_FOUND", 404));
        return convertToResponse(customer);
    }

    /**
     * Convert Customer entity to CustomerResponse DTO.
     */
    private CustomerResponse convertToResponse(Customer customer) {
        return CustomerResponse.builder()
            .id(customer.getId())
            .accountNumber(customer.getAccountNumber())
            .firstName(customer.getFirstName())
            .lastName(customer.getLastName())
            .email(customer.getEmail())
            .phoneNumber(customer.getPhoneNumber())
            .billingAddress(customer.getBillingAddress())
            .city(customer.getCity())
            .country(customer.getCountry())
            .postalCode(customer.getPostalCode())
            .registrationDate(customer.getRegistrationDate())
            .status(customer.getStatus().name())
            .billingCycleDay(customer.getBillingCycleDay())
            .paymentMethod(customer.getPaymentMethod())
            .build();
    }
}

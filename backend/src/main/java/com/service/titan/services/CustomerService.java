package com.service.titan.services;

import com.google.gson.Gson;
import com.service.titan.dto.Request.CustomerRequest;
import com.service.titan.dto.Request.JobDetailRequest;
import com.service.titan.dto.Request.LoginRequest;
import com.service.titan.dto.Response.CustomerResponse;
import com.service.titan.dto.Response.ResponseDto;
import com.service.titan.entity.*;
import com.service.titan.enums.Enums;
import com.service.titan.repository.RepositoryAccessor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class CustomerService {
    private final Logger LOGGER = LoggerFactory.getLogger(CustomerService.class);

    @Autowired
    private Gson gson;



    public ResponseDto<String> saveCustomer(CustomerRequest customerRequest) {
        LOGGER.info("[CustomerService >> saveCustomer] Creating new customer with details : {}", gson.toJson(customerRequest));
        try {

            Optional<Customer> existingCustomer = RepositoryAccessor.getCustomerRepository().findByEmailOrPhoneAndIsActiveAndIsDeleted(customerRequest.getEmail(), customerRequest.getPhone(), true, false);

            Customer customer;

            if (existingCustomer.isPresent()) {
                customer = existingCustomer.get();
            } else {
                customer = Customer.builder()
                        .name(customerRequest.getName())
                        .email(customerRequest.getEmail())
                        .address(customerRequest.getAddress())
                        .phone(customerRequest.getPhone())
                        .build();
                RepositoryAccessor.getCustomerRepository().save(customer);
            }

            JobDetailRequest jobDetailRequest = customerRequest.getJobDetailRequest();
            if (jobDetailRequest != null) {

                Optional<JobType> optionalJobType = RepositoryAccessor.getJobTypeRepository()
                        .findByIdAndIsActiveAndIsDeleted(jobDetailRequest.getJobTypeId(), true, false);

                if (optionalJobType.isEmpty()) {
                    return new ResponseDto<>(
                            HttpStatus.NOT_FOUND.value(),
                            "JobType not found",
                            HttpStatus.NOT_FOUND,
                            null);
                }

                JobDetail jobDetail = JobDetail.builder()
                        .jobType(optionalJobType.get())
                        .customer(customer)
                        .time(jobDetailRequest.getTime())
                        .date(jobDetailRequest.getDate())
                        .description(jobDetailRequest.getDescription())
                        .priority(Enums.Priority.valueOf(jobDetailRequest.getPriority()))
                        .status(Enums.Status.valueOf(jobDetailRequest.getStatus()))
                        .build();

                RepositoryAccessor.getJobDetailRepository().save(jobDetail);
            }

            return new ResponseDto<>(
                    HttpStatus.OK.value(),
                    existingCustomer.isPresent() ? "Customer already exists, only job detail saved" : "New customer & job detail saved",
                    HttpStatus.OK,
                    null);

        } catch (Exception e) {
            LOGGER.error("[CustomerService >> saveCustomer] Failed to create customer", e);
            throw new RuntimeException(e);
        }
    }


    public ResponseDto<CustomerResponse> getCustomerById(Long id) {
        LOGGER.info("[CustomerService >> getCustomerById] Fetching customer with id : {}", id);
        try {
            Customer customer = RepositoryAccessor.getCustomerRepository().findByIdAndIsActiveAndIsDeleted(id,true,false).orElseThrow(() -> new RuntimeException("Customer not found"));
            CustomerResponse customerResponse = CustomerResponse.builder()
                    .id(customer.getId())
                    .name(customer.getName())
                    .email(customer.getEmail())
                    .phone(customer.getPhone())
                    .address(customer.getAddress())
                    .build();
//            BcaUser customer = RepositoryAccessor.getBcaUserRepository().findById(id).orElseThrow(() -> new RuntimeException("Customer not found"));
//            CustomerResponse customerResponse = CustomerResponse.builder()
//                    .id(Long.valueOf(customer.getId()))
//                    .firstName(customer.getFirstname())
//                    .lastName(customer.getLastname())
//                    .legalName(customer.getLegalName())
//                    .email(customer.getEmailAddress())
//                    .phone(customer.getPhone())
//                    .address1(customer.getAddress1())
//                    .address2(customer.getAddress2())
//                    .city(customer.getCity())
//                    .state(customer.getState())
//                    .zipCode(customer.getZip())
//                    .country(customer.getCountry())
//                    .fax(customer.getFax())
//                    .build();
            return new ResponseDto<>(
                    HttpStatus.OK.value(),
                    "successfully fetched customer",
                    HttpStatus.OK,
                    customerResponse);
        } catch (Exception e) {
            LOGGER.error("[CustomerService >> getCustomerById] Failed to fetch customer", e);
            throw new RuntimeException(e);
        }
    }

    public ResponseDto<List<CustomerResponse>> getAllCustomers() {
        LOGGER.info("[CustomerService >> getAllCustomers] Fetching all customers");
        ResponseDto<List<CustomerResponse>> response = new ResponseDto<>();

        try {
            List<Customer> customers = RepositoryAccessor.getCustomerRepository().findByIsActiveAndIsDeleted(true, false);

            List<CustomerResponse> customerResponses = customers.stream()
                    .map(customer -> CustomerResponse.builder()
                            .id(customer.getId())
                            .name(customer.getName())
                            .email(customer.getEmail())
                            .phone(customer.getPhone())
                            .address(customer.getAddress())
                            .build())
                    .collect(Collectors.toList());
//            Role customerRole = RepositoryAccessor.getRoleRepository()
//                    .findByNameAndIsActiveAndIsDeleted("CUSTOMER", true, false)
//                    .orElseThrow(() -> new RuntimeException("Customer role not found"));
//
//            List<UserRole> customerUserRoles = RepositoryAccessor.getUserRoleRepository()
//                    .findByRoleIdAndIsActiveAndIsDeleted(customerRole.getId(), true, false);
//
//            List<Integer> customerUserIds = customerUserRoles.stream()
//                    .map(ur -> ur.getUser().getId())
//                    .distinct()
//                    .collect(Collectors.toList());
//
//            if (customerUserIds.isEmpty()) {
//                LOGGER.info("[CustomerService >> getAllCustomers] No customers found for CUSTOMER role");
//                response.setCode(HttpStatus.OK.value());
//                response.setMessage("no-customers-found");
//                response.setStatus(HttpStatus.OK);
//                response.setData(Collections.emptyList());
//                return response;
//            }
//
//            List<BcaUser> customers = RepositoryAccessor.getBcaUserRepository().findByIdIn(customerUserIds);
//
//            List<CustomerResponse> customerResponses = customers.stream()
//                    .map(user -> CustomerResponse.builder()
//                            .id(user.getId() != null ? user.getId().longValue() : null)
//                            .loginId(user.getLoginId())
//                            .firstName(user.getFirstname())
//                            .lastName(user.getLastname())
//                            .legalName(user.getLegalName())
//                            .email(user.getEmailAddress())
//                            .phone(user.getPhone())
//                            .address1(user.getAddress1())
//                            .address2(user.getAddress2())
//                            .city(user.getCity())
//                            .state(user.getState())
//                            .zipCode(user.getZip())
//                            .country(user.getCountry())
//                            .fax(user.getFax())
//                            .build())
//                    .collect(Collectors.toList());

            response.setCode(HttpStatus.OK.value());
            response.setMessage("successfully fetched all customers");
            response.setStatus(HttpStatus.OK);
            response.setData(customerResponses);

        } catch (Exception e) {
            LOGGER.error("[CustomerService >> getAllCustomers] Failed to fetch customers", e);
            response.setCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
            response.setMessage("internal-server-error-message");
            response.setStatus(HttpStatus.INTERNAL_SERVER_ERROR);
            response.setData(Collections.emptyList());
        }

        return response;
    }



    public ResponseDto<String> updateCustomer(CustomerRequest customerRequest) {
        LOGGER.info("[CustomerService >> updateCustomer] Updating customer with details: {}", gson.toJson(customerRequest));
        ResponseDto<String> response = new ResponseDto<>();
        try {
            if (customerRequest.getId() == null) {
                response.setCode(HttpStatus.BAD_REQUEST.value());
                response.setMessage("customer-id-is-required");
                response.setStatus(HttpStatus.BAD_REQUEST);
                response.setData(null);
                return response;
            }

            Customer customer = RepositoryAccessor.getCustomerRepository().findByIdAndIsActiveAndIsDeleted(customerRequest.getId(),true,false).orElseThrow(() -> new RuntimeException("Customer not found"));
            customer.setName(customerRequest.getName());
            customer.setEmail(customerRequest.getEmail());
            customer.setPhone(customerRequest.getPhone());
            customer.setAddress(customerRequest.getAddress());
            RepositoryAccessor.getCustomerRepository().save(customer);

            response.setCode(HttpStatus.OK.value());
            response.setMessage("successfully updated customer");
            response.setStatus(HttpStatus.OK);
            response.setData(null);

        } catch (NoSuchElementException e) {
            LOGGER.error("[CustomerService >> updateCustomer] Customer not found: {}", customerRequest.getId(), e);
            response.setCode(HttpStatus.NOT_FOUND.value());
            response.setMessage("customer-not-found");
            response.setStatus(HttpStatus.NOT_FOUND);
            response.setData(null);

        } catch (Exception e) {
            LOGGER.error("[CustomerService >> updateCustomer] Failed to update customer", e);
            response.setCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
            response.setMessage("internal-server-error-message");
            response.setStatus(HttpStatus.INTERNAL_SERVER_ERROR);
            response.setData(null);
        }

        return response;
    }


    public ResponseDto<String> deleteCustomer(Long id) {
        LOGGER.info("[CustomerService >> deleteCustomer] Deleting customer with id : {}", id);
        try{
            Customer customer = RepositoryAccessor.getCustomerRepository().findByIdAndIsActiveAndIsDeleted(id,true,false).orElseThrow(() -> new RuntimeException("Customer not found"));
            customer.setActive(false);
            customer.setDeleted(true);
            RepositoryAccessor.getCustomerRepository().save(customer);
            return new ResponseDto<>(
                    HttpStatus.OK.value(),
                    "successfully deleted customer",
                    HttpStatus.OK,
                    null);

        }catch (Exception e) {
            LOGGER.error("[CustomerService >> deleteCustomer] Failed to delete customer", e);
            throw new RuntimeException(e);
        }
    }

//    public ResponseDto<CustomerResponse> signup(CustomerRequest customerRequest) {
//        LOGGER.info(
//                "[AuthService >> signup] Creating new user with details: {}", gson.toJson(customerRequest));
//        ResponseDto<CustomerResponse> response = new ResponseDto<>();
//        try {
//            createUser(customerRequest, response);
//        } catch (Exception e) {
//            LOGGER.error("[AuthService >> signup] Exception while creating new Customer with details: {}", gson.toJson(customerRequest), e);
//            response.setCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
//            response.setMessage("internal-server-error-message");
//            response.setStatus(HttpStatus.INTERNAL_SERVER_ERROR);
//        }
//        return response;
//    }
//
//    private void createUser(CustomerRequest customerRequest, ResponseDto<CustomerResponse> response) {
//        Boolean isUserExistsByPhoneNumber = RepositoryAccessor.getBcaUserRepository().existsByPhone(customerRequest.getPhone());
//        if (!isUserExistsByPhoneNumber || Objects.isNull(customerRequest.getPhone())) {
//            Boolean isUserExistsByEmail = RepositoryAccessor.getBcaUserRepository().existsByEmailAddress(customerRequest.getEmail());
//            if (!isUserExistsByEmail) {
//                BcaUser user =
//                        BcaUser.builder()
//                                .firstname(customerRequest.getFirstName())
//                                .lastname(customerRequest.getLastName())
//                                .emailAddress(customerRequest.getEmail())
//                                .phone(customerRequest.getPhone())
//                                .password(customerRequest.getPassword())
//                                .legalName(customerRequest.getLegalName())
//                                .address1(customerRequest.getAddress1())
//                                .address2(customerRequest.getAddress2())
//                                .city(customerRequest.getCity())
//                                .state(customerRequest.getState())
//                                .zip(customerRequest.getZipCode())
//                                .country(customerRequest.getCountry())
//                                .fax(customerRequest.getFax())
//                                .loginId(customerRequest.getLoginId())
//                                .build();
//
//                RepositoryAccessor.getBcaUserRepository().save(user);
//                BcaUser savedUser = RepositoryAccessor.getBcaUserRepository().save(user);
//                LOGGER.info("[AuthService >> createUser] User: {} created successfully", user.getFirstname());
//
//                Optional<Role> optionalNewUserRole = RepositoryAccessor.getRoleRepository().findByNameAndIsActiveAndIsDeleted("CUSTOMER", true, false);
//                optionalNewUserRole.ifPresent(
//                        role -> RepositoryAccessor.getUserRoleRepository().save(UserRole.builder().role(role).user(savedUser).build()));
//                CustomerResponse userResponse =
//                        CustomerResponse.builder()
//                                .id(Long.valueOf(savedUser.getId()))
//                                .firstName(savedUser.getFirstname())
//                                .lastName(savedUser.getLastname())
//                                .phone(savedUser.getPhone())
//                                .email(savedUser.getEmailAddress())
//                                .build();
//
//                response.setData(userResponse);
//                response.setCode(HttpStatus.OK.value());
//                response.setMessage("signup-success-message");
//                response.setStatus(HttpStatus.OK);
//            } else {
//                response.setCode(HttpStatus.BAD_REQUEST.value());
//                response.setMessage("email-already-exists");
//                response.setStatus(HttpStatus.BAD_REQUEST);
//            }
//        } else {
//            response.setCode(HttpStatus.BAD_REQUEST.value());
//            response.setMessage("phone-already-exists");
//            response.setStatus(HttpStatus.BAD_REQUEST);
//        }
//    }
//
//    public ResponseDto<CustomerResponse> login(LoginRequest customerRequest) {
//        LOGGER.info("[AuthService >> login] Logging in user with email: {}", customerRequest.getGmail());
//        ResponseDto<CustomerResponse> response = new ResponseDto<>();
//
//        try {
//            BcaUser user = RepositoryAccessor.getBcaUserRepository().findByEmailAddress(customerRequest.getGmail()).orElseThrow(() -> new IllegalArgumentException("Invalid email or password"));
//            if (customerRequest.getPassword().equals(user.getPassword())){
//                Optional<UserRole> optionalUserRole = RepositoryAccessor.getUserRoleRepository().findByUserIdAndIsActiveAndIsDeleted(user.getId(), true, false);
//                CustomerResponse userResponse =
//                        CustomerResponse.builder()
//                                .id(Long.valueOf(user.getId()))
//                                .firstName(user.getFirstname())
//                                .lastName(user.getLastname())
//                                .email(user.getEmailAddress())
//                                .phone(user.getPhone())
//                                .build();
//
//                response.setData(userResponse);
//                response.setCode(HttpStatus.OK.value());
//                response.setMessage("login-success-message");
//                response.setStatus(HttpStatus.OK);
//            } else {
//                response.setCode(HttpStatus.BAD_REQUEST.value());
//                response.setMessage("invalid-credentials");
//                response.setStatus(HttpStatus.BAD_REQUEST);
//            }
//        } catch (Exception e) {
//            LOGGER.error("[AuthService >> login] Exception while logging in user with email: {}", customerRequest.getGmail(), e);
//            response.setCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
//            response.setMessage("internal-server-error-message");
//            response.setStatus(HttpStatus.INTERNAL_SERVER_ERROR);
//        }
//        return response;
//    }
}

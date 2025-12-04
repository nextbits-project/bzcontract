package com.service.titan.controller;

import com.service.titan.dto.Request.CustomerRequest;
import com.service.titan.dto.Request.LoginRequest;
import com.service.titan.dto.Response.CustomerResponse;
import com.service.titan.dto.Response.ResponseDto;
import com.service.titan.repository.ServiceAccessor;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("customer")
public class CustomerController {
    @PostMapping("save")
    public ResponseDto<String> saveCustomer(@RequestBody CustomerRequest customerRequest){
        return ServiceAccessor.getCustomerService().saveCustomer(customerRequest);
    }

    @GetMapping("get-by-id/{id}")
    public ResponseDto<CustomerResponse> getCustomerById(Long id){
        return ServiceAccessor.getCustomerService().getCustomerById(id);
    }

    @GetMapping("get-all")
    public ResponseDto<List<CustomerResponse>> getAllCustomers(){
        return ServiceAccessor.getCustomerService().getAllCustomers();
    }

    @PutMapping("update")
    public ResponseDto<String> updateCustomer(@RequestBody CustomerRequest customerRequest) {
        return ServiceAccessor.getCustomerService().updateCustomer(customerRequest);
    }
    @DeleteMapping("delete/{id}")
    public ResponseDto<String> deleteCustomer(@PathVariable Long id) {
        return ServiceAccessor.getCustomerService().deleteCustomer(id);
    }

//    @PostMapping("signup")
//    public ResponseDto<CustomerResponse> userSignup(@RequestBody @Valid CustomerRequest customerRequest) {
//        return ServiceAccessor.getCustomerService().signup(customerRequest);
//    }
//
//    @PostMapping("login")
//    public ResponseDto<CustomerResponse> userLogin(@RequestBody LoginRequest customerRequest) {
//        return ServiceAccessor.getCustomerService().login(customerRequest);
//    }
}

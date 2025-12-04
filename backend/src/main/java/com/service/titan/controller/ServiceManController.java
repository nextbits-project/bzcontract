package com.service.titan.controller;

import com.service.titan.dto.Request.ServiceManRequest;
import com.service.titan.dto.Response.ResponseDto;
import com.service.titan.dto.Response.ServiceManResponse;
import com.service.titan.repository.ServiceAccessor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("service-man")
public class ServiceManController {
    @PostMapping("save")
    public ResponseDto<String> saveServiceMan(@RequestBody ServiceManRequest serviceManRequest) {
        return ServiceAccessor.getServiceManServices().saveServiceMan(serviceManRequest);
    }

    @GetMapping("{id}")
    public ResponseDto<ServiceManResponse> getServiceManById(@PathVariable Long id) {
        return ServiceAccessor.getServiceManServices().getServiceManById(id);
    }

    @GetMapping("all")
    public ResponseDto<List<ServiceManResponse>> getAllServiceMan() {
        return ServiceAccessor.getServiceManServices().getAllServiceMan();
    }
    @PutMapping("update")
    public ResponseDto<String> updateServiceMan(@RequestBody ServiceManRequest serviceManRequest) {
        return ServiceAccessor.getServiceManServices().updateServiceMan(serviceManRequest);
    }
    @DeleteMapping("{id}")
    public ResponseDto<String> deleteServiceMan(@PathVariable Long id) {
        return ServiceAccessor.getServiceManServices().deleteServiceMan(id);
    }
}

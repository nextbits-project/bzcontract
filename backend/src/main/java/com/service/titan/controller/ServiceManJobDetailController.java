package com.service.titan.controller;

import com.service.titan.dto.Response.ResponseDto;
import com.service.titan.repository.ServiceAccessor;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("service-man-job-detail")
public class ServiceManJobDetailController {
    @PutMapping("assign-job-detail")
    public ResponseDto<String> assignJobDetailToServiceMan(@RequestParam Long serviceManId, @RequestParam Long jobDetailId){
        return ServiceAccessor.getServiceManJobDetailService().assignJobDetailToServiceMan(serviceManId, jobDetailId);
    }

}

package com.service.titan.controller;

import com.service.titan.dto.Request.CustomerRequest;
import com.service.titan.dto.Request.JobTypeRequest;
import com.service.titan.dto.Response.CustomerResponse;
import com.service.titan.dto.Response.JobTypeResponse;
import com.service.titan.dto.Response.ResponseDto;
import com.service.titan.repository.ServiceAccessor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("job-type")
public class JobTypeController {

    @PostMapping("save")
    public ResponseDto<String> saveJobType(@RequestBody JobTypeRequest jobTypeRequest){
        return ServiceAccessor.getJobTypeService().saveJobType(jobTypeRequest);
    }

    @GetMapping("get-by-id/{id}")
    public ResponseDto<JobTypeResponse> getJobTypeById(Long id){
        return ServiceAccessor.getJobTypeService().getJobTypeById(id);
    }

    @GetMapping("get-all")
    public ResponseDto<List<JobTypeResponse>> getAllJobType(){
        return ServiceAccessor.getJobTypeService().getAllJobType();
    }

    @PutMapping("update")
    public ResponseDto<String> updateJobType(@RequestBody JobTypeRequest jobTypeRequest) {
        return ServiceAccessor.getJobTypeService().updateJobType(jobTypeRequest);
    }
    @DeleteMapping("delete/{id}")
    public ResponseDto<String> deleteJobType(@PathVariable Long id) {
        return ServiceAccessor.getJobTypeService().deleteJobType(id);
    }
}

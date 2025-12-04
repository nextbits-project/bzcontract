package com.service.titan.controller;

import com.service.titan.dto.Request.JobDetailRequest;
import com.service.titan.dto.Request.JobTypeRequest;
import com.service.titan.dto.Response.JobDetailFullResponse;
import com.service.titan.dto.Response.JobDetailResponse;
import com.service.titan.dto.Response.JobTypeResponse;
import com.service.titan.dto.Response.ResponseDto;
import com.service.titan.repository.ServiceAccessor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("job-detail")
public class JobDetailController {
    @PostMapping("save")
    public ResponseDto<String> saveJobDetail(@RequestBody JobDetailRequest jobDetailRequest){
        return ServiceAccessor.getJobDetailService().saveJobDetail(jobDetailRequest);
    }

    @GetMapping("get-by-id/{id}")
    public ResponseDto<JobDetailResponse> getJobDetailById(Long id){
        return ServiceAccessor.getJobDetailService().getJobDetailById(id);
    }

    @GetMapping("get-detail/{id}")
    public ResponseDto<JobDetailResponse> jobDetail(Long id){
        return ServiceAccessor.getJobDetailService().jobDetail(id);
    }

    @GetMapping("get-all")
    public ResponseDto<List<JobDetailFullResponse>> getAllJobDetail(){
        return ServiceAccessor.getJobDetailService().getAllJobDetail();
    }

    @PutMapping("update")
    public ResponseDto<String> updateJobDetail(@RequestBody JobDetailRequest jobDetailRequest) {
        return ServiceAccessor.getJobDetailService().updateJobDetail(jobDetailRequest);
    }
    @DeleteMapping("delete/{id}")
    public ResponseDto<String> deleteJobDetail(@PathVariable Long id) {
        return ServiceAccessor.getJobDetailService().deleteJobDetail(id);
    }
}

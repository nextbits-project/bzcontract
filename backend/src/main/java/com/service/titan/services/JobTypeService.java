package com.service.titan.services;

import com.google.gson.Gson;
import com.service.titan.dto.Request.JobTypeRequest;
import com.service.titan.dto.Response.JobTypeResponse;
import com.service.titan.dto.Response.ResponseDto;
import com.service.titan.entity.JobType;
import com.service.titan.repository.RepositoryAccessor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobTypeService {
    private final Logger LOGGER = LoggerFactory.getLogger(JobTypeService.class);

    @Autowired
    private Gson gson;

    public ResponseDto<String> saveJobType(JobTypeRequest jobTypeRequest) {
        LOGGER.info("[JobTypeService >> saveJobType] Creating new job type with details : {}", gson.toJson(jobTypeRequest));
        try{
            JobType jobType = JobType.builder()
                    .name(jobTypeRequest.getName())
                    .description(jobTypeRequest.getDescription())
                    .build();
            RepositoryAccessor.getJobTypeRepository().save(jobType);
            return new ResponseDto<>(
                    HttpStatus.OK.value(),
                    "successfully save job type",
                    HttpStatus.OK,
                    null);

        }catch (Exception e) {
            LOGGER.error("[JobTypeService >> saveJobType] Failed to create job type", e);
            throw new RuntimeException(e);
        }
    }

    public ResponseDto<JobTypeResponse> getJobTypeById(Long id) {
        LOGGER.info("[JobTypeService >> getJobTypeById] Fetching job type with id : {}", id);
        try {
            JobType jobType = RepositoryAccessor.getJobTypeRepository().findByIdAndIsActiveAndIsDeleted(id,true,false).orElseThrow(() -> new RuntimeException("Job Type not found"));
            JobTypeResponse jobTypeResponse = JobTypeResponse.builder()
                    .id(jobType.getId())
                    .name(jobType.getName())
                    .description(jobType.getDescription())
                    .companyId(jobType.getCompany().getCompanyId())
                    .companyName(jobType.getCompany().getName())
                    .build();
            return new ResponseDto<>(
                    HttpStatus.OK.value(),
                    "successfully fetched job type",
                    HttpStatus.OK,
                    jobTypeResponse);
        } catch (Exception e) {
            LOGGER.error("[JobTypeService >> getJobTypeById] Failed to fetch job type", e);
            throw new RuntimeException(e);
        }
    }

    public ResponseDto<List<JobTypeResponse>> getAllJobType() {
        LOGGER.info("[JobTypeService >> getAllJobType] Fetching all job types");
        try {
            List<JobType> jobTypes = RepositoryAccessor.getJobTypeRepository().findByIsActiveAndIsDeleted(true,false);
            List<JobTypeResponse> jobTypeResponses = jobTypes.stream().map(jobType -> JobTypeResponse.builder()
                    .id(jobType.getId())
                    .name(jobType.getName())
                    .description(jobType.getDescription())
                    .build()).toList();
            return new ResponseDto<>(
                    HttpStatus.OK.value(),
                    "successfully fetched all job types",
                    HttpStatus.OK,
                    jobTypeResponses);
        } catch (Exception e) {
            LOGGER.error("[JobTypeService >> getAllJobType] Failed to fetch all job types", e);
            throw new RuntimeException(e);
        }
    }

    public ResponseDto<String> updateJobType(JobTypeRequest jobTypeRequest) {
        LOGGER.info("[JobTypeService >> updateJobType] Updating job type with details : {}", gson.toJson(jobTypeRequest));
        try{
            JobType jobType = RepositoryAccessor.getJobTypeRepository().findByIdAndIsActiveAndIsDeleted(jobTypeRequest.getId(),true,false).orElseThrow(() -> new RuntimeException("Job Type not found"));
            jobType.setName(jobTypeRequest.getName());
            jobType.setDescription(jobTypeRequest.getDescription());
            RepositoryAccessor.getJobTypeRepository().save(jobType);
            return new ResponseDto<>(
                    HttpStatus.OK.value(),
                    "successfully updated job type",
                    HttpStatus.OK,
                    null);

        }catch (Exception e) {
            LOGGER.error("[JobTypeService >> updateJobType] Failed to update job type", e);
            throw new RuntimeException(e);
        }
    }

    public ResponseDto<String> deleteJobType(Long id) {
        LOGGER.info("[JobTypeService >> deleteJobType] Deleting job type with ID: {}", id);
        try {
            JobType jobType = RepositoryAccessor.getJobTypeRepository().findByIdAndIsActiveAndIsDeleted(id, true, false).orElseThrow(() -> new RuntimeException("Job Type not found"));
            jobType.setActive(false);
            jobType.setDeleted(true);
            RepositoryAccessor.getJobTypeRepository().save(jobType);
            return new ResponseDto<>(
                    HttpStatus.OK.value(),
                    "successfully deleted job type",
                    HttpStatus.OK,
                    null);
        } catch (Exception e) {
            LOGGER.error("[JobTypeService >> deleteJobType] Failed to delete job type", e);
            throw new RuntimeException(e);
        }
    }
}

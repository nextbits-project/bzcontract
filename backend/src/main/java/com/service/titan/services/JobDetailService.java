package com.service.titan.services;

import com.google.gson.Gson;
import com.service.titan.dto.Request.JobDetailRequest;
import com.service.titan.dto.Response.JobDetailFullResponse;
import com.service.titan.dto.Response.JobDetailResponse;
import com.service.titan.dto.Response.MapMarkerResponse;
import com.service.titan.dto.Response.ResponseDto;
import com.service.titan.entity.*;
import com.service.titan.enums.Enums;
import com.service.titan.repository.RepositoryAccessor;
import com.service.titan.utils.GeoCodingUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class JobDetailService {
    private final Logger LOGGER = LoggerFactory.getLogger(JobDetailService.class);

    @Autowired
    private Gson gson;
    @Autowired
    private GeoCodingUtil geoCodingUtil;

    public ResponseDto<String> saveJobDetail(JobDetailRequest jobDetailRequest) {
        LOGGER.info("[JobDetailService >> saveJobDetail] Creating new job Detail with details : {}", gson.toJson(jobDetailRequest));
        try{
            Optional<JobType> optionalJobType = RepositoryAccessor.getJobTypeRepository().findByIdAndIsActiveAndIsDeleted(jobDetailRequest.getJobTypeId(),true,false);
            if(optionalJobType.isEmpty()){
                return new ResponseDto<>(
                        HttpStatus.NOT_FOUND.value(),
                        "JobType not found",
                        HttpStatus.NOT_FOUND,
                        null);
            }
            Optional<Customer> optionalCustomer = RepositoryAccessor.getCustomerRepository().findByIdAndIsActiveAndIsDeleted(jobDetailRequest.getCustomerId(),true,false);
            if(optionalCustomer.isEmpty()){
                return new ResponseDto<>(
                        HttpStatus.NOT_FOUND.value(),
                        "Customer not found",
                        HttpStatus.NOT_FOUND,
                        null);
            }

            JobDetail jobDetail = JobDetail.builder()
                    .jobType(optionalJobType.get())
                    .customer(optionalCustomer.get())
                    .time(jobDetailRequest.getTime())
                    .date(jobDetailRequest.getDate())
                    .description(jobDetailRequest.getDescription())
                    .priority(Enums.Priority.valueOf(jobDetailRequest.getPriority()))
                    .status(Enums.Status.valueOf(jobDetailRequest.getStatus()))
                    .build();
            RepositoryAccessor.getJobDetailRepository().save(jobDetail);
            return new ResponseDto<>(
                    HttpStatus.OK.value(),
                    "successfully save job detail",
                    HttpStatus.OK,
                    null);

        }catch (Exception e) {
            LOGGER.error("[JobDetailService >> saveJobDetail] Failed to create job detail", e);
            throw new RuntimeException(e);
        }

    }

    public ResponseDto<JobDetailResponse> getJobDetailById(Long id) {
        LOGGER.info("[JobDetailService >> getJobDetailById] Fetching job detail with id : {}", id);
        try {
            JobDetail jobDetail = RepositoryAccessor.getJobDetailRepository().findByIdAndIsActiveAndIsDeleted(id,true,false).orElseThrow(() -> new RuntimeException("Job Detail not found"));
            JobDetailResponse jobDetailResponse = JobDetailResponse.builder()
                    .id(jobDetail.getId())
                    .jobTypeId(jobDetail.getJobType().getId())
                    .jobTypeName(jobDetail.getJobType().getName())
                    .customerId(jobDetail.getCustomer().getId())
                    .customerName(jobDetail.getCustomer().getName())
                    .time(jobDetail.getTime())
                    .date(jobDetail.getDate())
                    .description(jobDetail.getDescription())
                    .priority(String.valueOf(jobDetail.getPriority()))
                    .status(String.valueOf(jobDetail.getStatus()))
                    .build();
            return new ResponseDto<>(
                    HttpStatus.OK.value(),
                    "successfully fetched job detail",
                    HttpStatus.OK,
                    jobDetailResponse);
        } catch (Exception e) {
            LOGGER.error("[JobDetailService >> getJobDetailById] Failed to fetch job detail", e);
            throw new RuntimeException(e);
        }
    }

    public ResponseDto<List<JobDetailFullResponse>> getAllJobDetail() {
        LOGGER.info("[JobDetailService >> getAllJobDetail] Fetching all job details");
        try {
            List<JobDetail> jobDetails =
                    RepositoryAccessor.getJobDetailRepository()
                            .findByIsActiveAndIsDeleted(true, false);

            List<JobDetailFullResponse> jobDetailResponses = jobDetails.stream().map(jobDetail -> {

                ServiceManJobDetail serviceManJobDetail =
                        RepositoryAccessor.getServiceManJobDetailRepository()
                                .findByJobDetailAndIsActiveAndIsDeleted(jobDetail, true, false)
                                .orElse(null);

                return JobDetailFullResponse.builder()
                        .id(jobDetail.getId())
                        .jobTypeId(jobDetail.getJobType().getId())
                        .jobTypeName(jobDetail.getJobType().getName())
                        .customerId(jobDetail.getCustomer().getId())
                        .customerName(jobDetail.getCustomer().getName())
                        .customerCity(jobDetail.getCustomer().getCity())
                        .customerAddress(jobDetail.getCustomer().getAddress())
                        .customerPhone(jobDetail.getCustomer().getPhone())
                        .customerState(jobDetail.getCustomer().getState())
                        .customerZip(jobDetail.getCustomer().getZipCode())
                        .time(jobDetail.getTime())
                        .date(jobDetail.getDate())
                        .description(jobDetail.getDescription())
                        .priority(String.valueOf(jobDetail.getPriority()))
                        .status(String.valueOf(jobDetail.getStatus()))
                        .serviceId(serviceManJobDetail != null ? serviceManJobDetail.getServiceMan().getId() : null)
                        .ServiceName(serviceManJobDetail != null ? serviceManJobDetail.getServiceMan().getName() : null)
                        .serviceAddress(serviceManJobDetail!= null ? serviceManJobDetail.getServiceMan().getAddress() : null)
                        .isActive(jobDetail.isActive())
                        .build();

            }).toList();

            return new ResponseDto<>(
                    HttpStatus.OK.value(),
                    "successfully fetched all job details",
                    HttpStatus.OK,
                    jobDetailResponses);

        } catch (Exception e) {
            LOGGER.error("[JobDetailService >> getAllJobDetail] Failed to fetch all job details", e);
            throw new RuntimeException(e);
        }
    }


    public ResponseDto<String> updateJobDetail(JobDetailRequest jobDetailRequest) {
        LOGGER.info("[JobDetailService >> updateJobDetail] Updating job detail with id : {}", jobDetailRequest.getId());
        try {
            Optional<JobDetail> optionalJobDetail = RepositoryAccessor.getJobDetailRepository().findByIdAndIsActiveAndIsDeleted(jobDetailRequest.getId(), true, false);
            if (optionalJobDetail.isEmpty()) {
                return new ResponseDto<>(
                        HttpStatus.NOT_FOUND.value(),
                        "Job Detail not found",
                        HttpStatus.NOT_FOUND,
                        null);
            }
            JobDetail jobDetail = optionalJobDetail.get();

            Optional<JobType> optionalJobType = RepositoryAccessor.getJobTypeRepository().findByIdAndIsActiveAndIsDeleted(jobDetailRequest.getJobTypeId(), true, false);
            if (optionalJobType.isEmpty()) {
                return new ResponseDto<>(
                        HttpStatus.NOT_FOUND.value(),
                        "JobType not found",
                        HttpStatus.NOT_FOUND,
                        null);
            }
            Optional<Customer> optionalCustomer = RepositoryAccessor.getCustomerRepository().findByIdAndIsActiveAndIsDeleted(jobDetailRequest.getCustomerId(), true, false);
            if (optionalCustomer.isEmpty()) {
                return new ResponseDto<>(
                        HttpStatus.NOT_FOUND.value(),
                        "Customer not found",
                        HttpStatus.NOT_FOUND,
                        null);
            }

            jobDetail.setJobType(optionalJobType.get());
            jobDetail.setCustomer(optionalCustomer.get());
            jobDetail.setTime(jobDetailRequest.getTime());
            jobDetail.setDate(jobDetailRequest.getDate());
            jobDetail.setDescription(jobDetailRequest.getDescription());
            jobDetail.setPriority(Enums.Priority.valueOf(jobDetailRequest.getPriority()));
            jobDetail.setStatus(Enums.Status.valueOf(jobDetailRequest.getStatus()));

            RepositoryAccessor.getJobDetailRepository().save(jobDetail);
            return new ResponseDto<>(
                    HttpStatus.OK.value(),
                    "successfully updated job detail",
                    HttpStatus.OK,
                    null);

        } catch (Exception e) {
            LOGGER.error("[JobDetailService >> updateJobDetail] Failed to update job detail", e);
            throw new RuntimeException(e);
        }
    }

    public ResponseDto<String> deleteJobDetail(Long id) {
        LOGGER.info("[JobDetailService >> deleteJobDetail] Deleting job detail with id : {}", id);
        try{
            Optional<JobDetail> optionalJobDetail = RepositoryAccessor.getJobDetailRepository().findByIdAndIsActiveAndIsDeleted(id,true,false);
            if(optionalJobDetail.isEmpty()){
                return new ResponseDto<>(
                        HttpStatus.NOT_FOUND.value(),
                        "Job Detail not found",
                        HttpStatus.NOT_FOUND,
                        null);
            }
            JobDetail jobDetail = optionalJobDetail.get();
            jobDetail.setActive(false);
            jobDetail.setDeleted(true);
            RepositoryAccessor.getJobDetailRepository().save(jobDetail);
            return new ResponseDto<>(
                    HttpStatus.OK.value(),
                    "successfully deleted job detail",
                    HttpStatus.OK,
                    null);
        }catch (Exception e) {
            LOGGER.error("[JobDetailService >> deleteJobDetail] Failed to delete job detail", e);
            throw new RuntimeException(e);
        }
    }

    public ResponseDto<JobDetailResponse> jobDetail(Long id) {
        LOGGER.info("[JobDetailService >> jobDetail] Fetching job detail with id : {}", id);
        try {
            JobDetail jobDetail = RepositoryAccessor.getJobDetailRepository().findByIdAndIsActiveAndIsDeleted(id,true,false).orElseThrow(() -> new RuntimeException("Job Detail not found"));
            ServiceManJobDetail serviceManJobDetail = RepositoryAccessor.getServiceManJobDetailRepository().findByJobDetailAndIsActiveAndIsDeleted(jobDetail,true,false).orElse(null);
            if (serviceManJobDetail == null) {
                return new ResponseDto<>(
                        HttpStatus.NOT_FOUND.value(),
                        "No Service Man assigned to this Job Detail",
                        HttpStatus.NOT_FOUND,
                        null);
            }
            JobDetailResponse jobDetailResponse = JobDetailResponse.builder()
                    .id(jobDetail.getId())
                    .jobTypeId(jobDetail.getJobType().getId())
                    .jobTypeName(jobDetail.getJobType().getName())
                    .customerId(jobDetail.getCustomer().getId())
                    .customerName(jobDetail.getCustomer().getName())
                    .time(jobDetail.getTime())
                    .date(jobDetail.getDate())
                    .description(jobDetail.getDescription())
                    .priority(String.valueOf(jobDetail.getPriority()))
                    .status(String.valueOf(jobDetail.getStatus()))
                    .serviceId(serviceManJobDetail.getServiceMan().getId())
                    .ServiceName(serviceManJobDetail.getServiceMan().getName())
                    .isActive(jobDetail.isActive())
                    .build();
            return new ResponseDto<>(
                    HttpStatus.OK.value(),
                    "successfully fetched job detail",
                    HttpStatus.OK,
                    jobDetailResponse);
        } catch (Exception e) {
            LOGGER.error("[JobDetailService >> jobDetail] Failed to fetch job detail", e);
            throw new RuntimeException(e);
        }
    }

    public ResponseDto<List<MapMarkerResponse>> getMapData() {
        List<JobDetail> jobs = RepositoryAccessor.getJobDetailRepository().findByIsActiveAndIsDeleted(true, false);
        List<MapMarkerResponse> mapData = new ArrayList<>();

        for (JobDetail job : jobs) {
            ServiceManJobDetail s = RepositoryAccessor.getServiceManJobDetailRepository().findByJobDetailAndIsActiveAndIsDeleted(job, true, false).orElse(null);

            if (s == null) {
                continue;
            }

            String customerAddress = job.getCustomer().getAddress() + ", " + job.getCustomer().getCity() + ", " + job.getCustomer().getState();
            String technicianAddress = s.getServiceMan().getAddress();

            double[] customerLatLng = geoCodingUtil.getLatLng(customerAddress);
            double[] serviceLatLng = geoCodingUtil.getLatLng(technicianAddress);

            if (customerLatLng == null || serviceLatLng == null) {

                continue;
            }

            mapData.add(
                    MapMarkerResponse.builder()
                            .jobId(job.getId())
                            .customerName(job.getCustomer().getName())
                            .customerAddress(customerAddress)
                            .customerLat(customerLatLng[0])
                            .customerLng(customerLatLng[1])
                            .serviceManName(s.getServiceMan().getName())
                            .serviceManAddress(technicianAddress)
                            .serviceManLat(serviceLatLng[0])
                            .serviceManLng(serviceLatLng[1])
                            .build()
            );
        }

        return new ResponseDto<>(
                HttpStatus.OK.value(),
                "Map data",
                HttpStatus.OK,
                mapData
        );
    }
}

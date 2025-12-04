package com.service.titan.services;

import com.google.gson.Gson;
import com.service.titan.dto.Response.ResponseDto;
import com.service.titan.entity.Customer;
import com.service.titan.entity.JobDetail;
import com.service.titan.entity.ServiceMan;
import com.service.titan.entity.ServiceManJobDetail;
import com.service.titan.repository.RepositoryAccessor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ServiceManJobDetailService {
    private final Logger LOGGER = LoggerFactory.getLogger(ServiceManJobDetailService.class);

    @Autowired
    private Gson gson;

    @Autowired
    private EmailService emailService;

    public ResponseDto<String> assignJobDetailToServiceMan(Long serviceManId, Long jobDetailId) {
        LOGGER.info("[ServiceManJobDetailService >> assignJobDetailToServiceMan] Assigning job detail with id : {} to service man with id : {}", jobDetailId, serviceManId);

        try {
            Optional<ServiceMan> optionalServiceMan =
                    RepositoryAccessor.getServiceManRepository()
                            .findByIdAndIsActiveAndIsDeleted(serviceManId, true, false);

            if (optionalServiceMan.isEmpty()) {
                return new ResponseDto<>(HttpStatus.NOT_FOUND.value(), "ServiceMan not found", HttpStatus.NOT_FOUND, null);
            }

            Optional<JobDetail> optionalJobDetail =
                    RepositoryAccessor.getJobDetailRepository()
                            .findByIdAndIsActiveAndIsDeleted(jobDetailId, true, false);

            if (optionalJobDetail.isEmpty()) {
                return new ResponseDto<>(HttpStatus.NOT_FOUND.value(), "JobDetail not found", HttpStatus.NOT_FOUND, null);
            }

            ServiceMan serviceMan = optionalServiceMan.get();
            JobDetail jobDetail = optionalJobDetail.get();
            Customer customer = jobDetail.getCustomer();


            ServiceManJobDetail serviceManJobDetail = new ServiceManJobDetail();
            serviceManJobDetail.setServiceMan(serviceMan);
            serviceManJobDetail.setJobDetail(jobDetail);
            RepositoryAccessor.getServiceManJobDetailRepository().save(serviceManJobDetail);


            String serviceManSubject = "New Job Assigned";
            String serviceManBody =
                    "Hello " + serviceMan.getName() + ",\n\n" +
                            "You have been assigned a new job.\n\n" +
                            "Job ID: " + jobDetail.getId() + "\n" +
                            "Customer Name: " + customer.getName() + "\n" +
                            "Customer Phone: " + customer.getPhone() + "\n" +
                            "Customer Email: " + customer.getEmail() + "\n\n" +
                            "Please contact the customer shortly.\n\n" +
                            "Thank You,\nTitan Services";

            emailService.sendEmail(serviceMan.getEmail(), serviceManSubject, serviceManBody);



            String customerSubject = "Service Man Assigned for Your Job";
            String customerBody =
                    "Hello " + customer.getName() + ",\n\n" +
                            "A service man has been assigned for your job request.\n\n" +
                            "Service Man Details:\n" +
                            "Name: " + serviceMan.getName() + "\n" +
                            "Phone: " + serviceMan.getPhone() + "\n" +
                            "Email: " + serviceMan.getEmail() + "\n\n" +
                            "They will contact you soon.\n\n" +
                            "Thank You,\nTitan Services";

            emailService.sendEmail(customer.getEmail(), customerSubject, customerBody);



            return new ResponseDto<>(
                    HttpStatus.OK.value(),
                    "Successfully assigned job detail to service man",
                    HttpStatus.OK,
                    null
            );

        } catch (Exception e) {
            LOGGER.error("[ServiceManJobDetailService >> assignJobDetailToServiceMan] Failed to assign job detail to service man", e);
            throw new RuntimeException(e);
        }
    }

}

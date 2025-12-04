package com.service.titan.repository;

import com.service.titan.dao.JobDetailRepository;
import com.service.titan.services.*;
import lombok.Getter;
import org.springframework.stereotype.Service;

@Service
public class ServiceAccessor {
    @Getter private static ServiceManServices serviceManServices;
    @Getter private static CustomerService customerService;
    @Getter private static JobTypeService jobTypeService;
    @Getter private static JobDetailService jobDetailService;
    @Getter private static ServiceManJobDetailService serviceManJobDetailService;
    @Getter private static GenericService genericService;
    @Getter private static InvoiceService invoiceService;
    ServiceAccessor(ServiceManServices serviceManServices, CustomerService customerService, JobTypeService jobTypeService,
                    JobDetailService jobDetailService, ServiceManJobDetailService serviceManJobDetailService, GenericService genericService, InvoiceService invoiceService) {
        ServiceAccessor.invoiceService = invoiceService;
        ServiceAccessor.genericService = genericService;
        ServiceAccessor.serviceManJobDetailService = serviceManJobDetailService;
        ServiceAccessor.jobDetailService = jobDetailService;
        ServiceAccessor.jobTypeService = jobTypeService;
        ServiceAccessor.customerService = customerService;
        ServiceAccessor.serviceManServices = serviceManServices;
    }

}

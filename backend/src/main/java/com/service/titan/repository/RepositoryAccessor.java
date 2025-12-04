package com.service.titan.repository;

import com.service.titan.dao.*;
import lombok.Getter;
import org.springframework.stereotype.Service;

@Service
public class RepositoryAccessor {
    @Getter private static ServiceManRepository serviceManRepository;
    @Getter private static CustomerRepository customerRepository;
    @Getter private static JobTypeRepository jobTypeRepository;
    @Getter private static JobDetailRepository jobDetailRepository;
    @Getter private static ServiceManJobDetailRepository serviceManJobDetailRepository;
    @Getter private static BcaUserRepository bcaUserRepository;
    @Getter private static RoleRepository roleRepository;
    @Getter private static UserRoleRepository userRoleRepository;
    @Getter private static InvoiceRepository invoiceRepository;
    RepositoryAccessor(ServiceManRepository serviceManRepository, CustomerRepository customerRepository, JobTypeRepository jobTypeRepository,
                       JobDetailRepository jobDetailRepository, ServiceManJobDetailRepository serviceManJobDetailRepository,
                       BcaUserRepository bcaUserRepository, RoleRepository roleRepository, UserRoleRepository userRoleRepository, InvoiceRepository invoiceRepository) {
        RepositoryAccessor.invoiceRepository = invoiceRepository;
        RepositoryAccessor.userRoleRepository = userRoleRepository;
        RepositoryAccessor.roleRepository = roleRepository;
        RepositoryAccessor.bcaUserRepository = bcaUserRepository;
        RepositoryAccessor.serviceManJobDetailRepository = serviceManJobDetailRepository;
        RepositoryAccessor.jobDetailRepository = jobDetailRepository;
        RepositoryAccessor.jobTypeRepository = jobTypeRepository;
        RepositoryAccessor.customerRepository = customerRepository;
        RepositoryAccessor.serviceManRepository = serviceManRepository;
    }
}

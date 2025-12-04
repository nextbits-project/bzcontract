package com.service.titan.services;

import com.google.gson.Gson;
import com.service.titan.dto.Request.ServiceManRequest;
import com.service.titan.dto.Response.ResponseDto;
import com.service.titan.dto.Response.ServiceManResponse;
import com.service.titan.entity.BcaUser;
import com.service.titan.entity.Role;
import com.service.titan.entity.ServiceMan;
import com.service.titan.entity.UserRole;
import com.service.titan.repository.RepositoryAccessor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServiceManServices {
    private final Logger LOGGER = LoggerFactory.getLogger(ServiceManServices.class);

    @Autowired private Gson gson;

    public ResponseDto<String> saveServiceMan(ServiceManRequest serviceManRequest) {
        LOGGER.info("[ServiceManServices >> saveServiceMan] Creating new serviceMan with details : {}", gson.toJson(serviceManRequest));
        try{
            BcaUser bcaUser = BcaUser.builder()
                    .phone(serviceManRequest.getPhone())
                    .emailAddress(serviceManRequest.getEmail())
                    .password(serviceManRequest.getPassword())
                    .confirmPassword(serviceManRequest.getPassword())
                    .build();
            RepositoryAccessor.getBcaUserRepository().save(bcaUser);
            ServiceMan serviceMan = ServiceMan.builder()
                    .name(serviceManRequest.getName())
                    .phone(serviceManRequest.getPhone())
                    .email(serviceManRequest.getEmail())
                    .address(serviceManRequest.getAddress())
                    .specialization(serviceManRequest.getSpecialization())
                    .city(serviceManRequest.getCity())
                    .currentLocation(serviceManRequest.getCurrentLocation())
                    .rating(serviceManRequest.getRating())
                    .skills(serviceManRequest.getSkills())
                    .state(serviceManRequest.getState())
                    .skills(serviceManRequest.getSkills())
                    .experienceYears(serviceManRequest.getExperienceYears())
                    .notes(serviceManRequest.getNotes())
                    .technicianCode(serviceManRequest.getTechnicianCode())
                    .zipCode(serviceManRequest.getZipCode())
                    .availabilityStatus(serviceManRequest.getAvailabilityStatus())
                    .build();
            RepositoryAccessor.getServiceManRepository().save(serviceMan);
            Optional<Role> optionalRole = RepositoryAccessor.getRoleRepository().findByNameAndIsActiveAndIsDeleted("SERVICE_MAN",true,false);
            if(optionalRole.isPresent()){
                UserRole userRole = UserRole.builder()
                        .user(bcaUser)
                        .role(optionalRole.get())
                        .build();
                RepositoryAccessor.getUserRoleRepository().save(userRole);
            }

            return new ResponseDto<>(
                    HttpStatus.OK.value(),
                    "successfully save serviceman",
                    HttpStatus.OK,
                    null);

        }catch (Exception e){
            LOGGER.error("[ServiceManServices >> saveServiceMan] Failed to create serviceMan", e);
            throw new RuntimeException(e);
        }

    }

    public ResponseDto<ServiceManResponse> getServiceManById(Long id) {
        LOGGER.info("[ServiceManServices >> getServiceManById] Fetching serviceMan with id : {}", id);
        try {
            ServiceMan serviceMan = RepositoryAccessor.getServiceManRepository().findByIdAndIsActiveAndIsDeleted(id,true,false).orElseThrow(() -> new RuntimeException("ServiceMan not found"));
            ServiceManResponse serviceManResponse = ServiceManResponse.builder()
                    .id(serviceMan.getId())
                    .name(serviceMan.getName())
                    .email(serviceMan.getEmail())
                    .phone(serviceMan.getPhone())
                    .imageUrl(serviceMan.getImageUrl())
                    .technicianCode(serviceMan.getTechnicianCode())
                    .specialization(serviceMan.getSpecialization())
                    .skills(serviceMan.getSkills())
                    .availabilityStatus(serviceMan.getAvailabilityStatus())
                    .currentLocation(serviceMan.getCurrentLocation())
                    .rating(serviceMan.getRating())
                    .experienceYears(serviceMan.getExperienceYears())
                    .address(serviceMan.getAddress())
                    .city(serviceMan.getCity())
                    .state(serviceMan.getState())
                    .zipCode(serviceMan.getZipCode())
                    .assignedJobsCount(serviceMan.getAssignedJobsCount())
                    .completedJobsCount(serviceMan.getCompletedJobsCount())
                    .notes(serviceMan.getNotes())
                    .build();
            return new ResponseDto<>(
                    HttpStatus.OK.value(),
                    "successfully fetched serviceman",
                    HttpStatus.OK,
                    serviceManResponse);
        } catch (Exception e) {
            LOGGER.error("[ServiceManServices >> getServiceManById] Failed to fetch serviceMan", e);
            throw new RuntimeException(e);
        }
    }

    public ResponseDto<List<ServiceManResponse>> getAllServiceMan() {
        LOGGER.info("[ServiceManServices >> getAllServiceMan] Fetching all serviceMan");
        try {
            List<ServiceMan> serviceManList = RepositoryAccessor.getServiceManRepository().findByIsActiveAndIsDeleted(true,false);
            List<ServiceManResponse> serviceManResponses = serviceManList.stream().map(serviceMan -> ServiceManResponse.builder()
                    .id(serviceMan.getId())
                    .name(serviceMan.getName())
                    .email(serviceMan.getEmail())
                    .phone(serviceMan.getPhone())
                    .imageUrl(serviceMan.getImageUrl())
                    .technicianCode(serviceMan.getTechnicianCode())
                    .specialization(serviceMan.getSpecialization())
                    .skills(serviceMan.getSkills())
                    .availabilityStatus(serviceMan.getAvailabilityStatus())
                    .currentLocation(serviceMan.getCurrentLocation())
                    .rating(serviceMan.getRating())
                    .experienceYears(serviceMan.getExperienceYears())
                    .address(serviceMan.getAddress())
                    .city(serviceMan.getCity())
                    .state(serviceMan.getState())
                    .zipCode(serviceMan.getZipCode())
                    .assignedJobsCount(serviceMan.getAssignedJobsCount())
                    .completedJobsCount(serviceMan.getCompletedJobsCount())
                    .notes(serviceMan.getNotes())
                    .build()).toList();
            return new ResponseDto<>(
                    HttpStatus.OK.value(),
                    "successfully fetched all serviceman",
                    HttpStatus.OK,
                    serviceManResponses);
        } catch (Exception e) {
            LOGGER.error("[ServiceManServices >> getAllServiceMan] Failed to fetch all serviceMan", e);
            throw new RuntimeException(e);
        }
    }

    public ResponseDto<String> updateServiceMan(ServiceManRequest serviceManRequest) {
        LOGGER.info("[ServiceManServices >> updateServiceMan] Updating serviceMan with details : {}", gson.toJson(serviceManRequest));
        try{
            ServiceMan serviceMan = RepositoryAccessor.getServiceManRepository().findByIdAndIsActiveAndIsDeleted(serviceManRequest.getId(),true,false).orElseThrow(() -> new RuntimeException("ServiceMan not found"));
            serviceMan.setName(serviceManRequest.getName());
            serviceMan.setPhone(serviceManRequest.getPhone());
            serviceMan.setEmail(serviceManRequest.getEmail());
            serviceMan.setAddress(serviceManRequest.getAddress());
            serviceMan.setSpecialization(serviceManRequest.getSpecialization());
            serviceMan.setCity(serviceManRequest.getCity());
            serviceMan.setCurrentLocation(serviceManRequest.getCurrentLocation());
            serviceMan.setRating(serviceManRequest.getRating());
            serviceMan.setSkills(serviceManRequest.getSkills());
            serviceMan.setState(serviceManRequest.getState());
            serviceMan.setSkills(serviceManRequest.getSkills());
            serviceMan.setExperienceYears(serviceManRequest.getExperienceYears());
            serviceMan.setNotes(serviceManRequest.getNotes());
            serviceMan.setTechnicianCode(serviceManRequest.getTechnicianCode());
            serviceMan.setZipCode(serviceManRequest.getZipCode());
            serviceMan.setAvailabilityStatus(serviceManRequest.getAvailabilityStatus());
            RepositoryAccessor.getServiceManRepository().save(serviceMan);
            return new ResponseDto<>(
                    HttpStatus.OK.value(),
                    "successfully updated serviceman",
                    HttpStatus.OK,
                    null);

        }catch (Exception e){
            LOGGER.error("[ServiceManServices >> updateServiceMan] Failed to update serviceMan", e);
            throw new RuntimeException(e);
        }
    }

    public ResponseDto<String> deleteServiceMan(Long id) {
        LOGGER.info("[ServiceManServices >> deleteServiceMan] Deleting serviceMan with id : {}", id);
        try {
            ServiceMan serviceMan = RepositoryAccessor.getServiceManRepository().findByIdAndIsActiveAndIsDeleted(id,true,false).orElseThrow(() -> new RuntimeException("ServiceMan not found"));
            serviceMan.setActive(false);
            serviceMan.setDeleted(true);
            RepositoryAccessor.getServiceManRepository().save(serviceMan);
            return new ResponseDto<>(
                    HttpStatus.OK.value(),
                    "successfully deleted serviceman",
                    HttpStatus.OK,
                    null);
        } catch (Exception e) {
            LOGGER.error("[ServiceManServices >> deleteServiceMan] Failed to delete serviceMan", e);
            throw new RuntimeException(e);
        }
    }
}

package com.service.titan.services;

import com.google.gson.Gson;
import com.service.titan.entity.Role;
import com.service.titan.repository.RepositoryAccessor;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

@Service
public class GenericService {

    public void seedRoles() {
        List<String> roleNames = Arrays.asList("CUSTOMER", "SERVICE_MAN", "ADMIN");

        for (String roleName : roleNames) {
            // check if role already exists
            if (!RepositoryAccessor.getRoleRepository().existsByName(roleName)) {
                Role role = new Role();
                role.setActive(true);
                role.setDeleted(false);
                role.setName(roleName);
                RepositoryAccessor.getRoleRepository().save(role);
            }
        }
    }


}

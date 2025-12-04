package com.service.titan.utils;


import com.service.titan.repository.ServiceAccessor;
import com.service.titan.services.GenericService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {
    @Autowired private GenericService genericService;

    public void run(String... args) throws Exception {
        ServiceAccessor.getGenericService().seedRoles();

    }
}

package com.msvc.healt.infraestructer.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class EmployeeClientConfig {

    @Bean 
    RestClient employeeRestClient(@Value("${employee.base-url}") String baseUrl) {
        return RestClient.create(baseUrl);
    }

}

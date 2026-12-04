package com.msvc.healt.infraestructer.adapter.employee.out.http;

import java.util.Optional;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import com.msvc.healt.domain.port.out.EmployeePort;

@Component
public class EmployeeHttpAdapter implements EmployeePort {

    private final RestClient restClient;

    public EmployeeHttpAdapter(RestClient restClient) {
        this.restClient = restClient;
    }

    @Override
    public Optional<String> findFullNameById(Long employeeId) {

        try {
            String fullName = restClient.get()
                    .uri("/employee/id?id={id}", employeeId)
                    .retrieve()
                    .body(String.class);

            return Optional.ofNullable(fullName).filter(name -> !name.isBlank());
        } catch (Exception e) {
            return Optional.empty();
        }
    }

}

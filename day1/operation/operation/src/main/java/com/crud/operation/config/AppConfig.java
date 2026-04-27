package com.crud.operation.config;

import com.crud.operation.dto.EmployeeDTO;
import com.crud.operation.entity.Employee;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    // ✅ PATCH (ignore null + skip id)
    @Bean(name = "patchMapper")
    public ModelMapper patchMapper() {
        ModelMapper mapper = new ModelMapper();

        mapper.getConfiguration().setSkipNullEnabled(true);

        mapper.typeMap(EmployeeDTO.class, Employee.class)
                .addMappings(m -> m.skip(Employee::setId)); // 👈 IMPORTANT

        return mapper;
    }

    // ✅ PUT (full update + skip id)
    @Bean(name = "putMapper")
    public ModelMapper putMapper() {
        ModelMapper mapper = new ModelMapper();

        mapper.typeMap(EmployeeDTO.class, Employee.class)
                .addMappings(m -> m.skip(Employee::setId)); // 👈 IMPORTANT

        return mapper;
    }
}
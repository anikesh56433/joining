package com.crud.operation.service;

import com.crud.operation.dto.EmployeeDTO;
import com.crud.operation.entity.Employee;
import com.crud.operation.repository.EmployeeInterface;
import org.springframework.stereotype.Service;

import com.crud.operation.dto.EmployeeDTO;
import java.util.List;

public interface EmployeeService {

    EmployeeDTO create(EmployeeDTO employee);

    List<EmployeeDTO> getAll();

    EmployeeDTO getById(Long id);

    void deleteById(Long id);

    EmployeeDTO updatePartial(Long id, EmployeeDTO dto);

    EmployeeDTO updateFully(Long id, EmployeeDTO dto);
}
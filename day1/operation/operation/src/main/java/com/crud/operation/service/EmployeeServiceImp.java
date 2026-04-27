package com.crud.operation.service;

import com.crud.operation.dto.EmployeeDTO;
import com.crud.operation.entity.Employee;
import com.crud.operation.repository.EmployeeInterface;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
 class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeInterface employeeInterface;
    private final ModelMapper patchMapper;
    private final ModelMapper putMapper;

    public EmployeeServiceImpl(EmployeeInterface employeeInterface,
                               @Qualifier("patchMapper") ModelMapper patchMapper,
                               @Qualifier("putMapper") ModelMapper putMapper) {
        this.employeeInterface = employeeInterface;
        this.patchMapper = patchMapper;
        this.putMapper = putMapper;
    }

    // ✅ CREATE
    @Override
    public EmployeeDTO create(EmployeeDTO dto) {

        // DTO → Entity
        Employee entity = putMapper.map(dto, Employee.class);

        // Save
        Employee saved = employeeInterface.save(entity);

        // Entity → DTO
        return putMapper.map(saved, EmployeeDTO.class);
    }

    // ✅ GET ALL
    @Override
    public List<EmployeeDTO> getAll() {
        return employeeInterface.findAll()
                .stream()
                .map(emp -> putMapper.map(emp, EmployeeDTO.class))
                .toList();
    }

    // ✅ GET BY ID (Fixed ❗)
    @Override
    public EmployeeDTO getById(Long id) {

        Employee emp = employeeInterface.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

        return putMapper.map(emp, EmployeeDTO.class);
    }

    // ✅ DELETE (Improved ❗)
    @Override
    public void deleteById(Long id) {

        Employee emp = employeeInterface.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

        employeeInterface.delete(emp);
    }

    // ✅ PARTIAL UPDATE (PATCH)
    @Override
    public EmployeeDTO updatePartial(Long id, EmployeeDTO dto) {

        Employee existing = employeeInterface.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

        // Null ignore (patchMapper)
        patchMapper.map(dto, existing);

        Employee saved = employeeInterface.save(existing);

        return putMapper.map(saved, EmployeeDTO.class);
    }

    // ✅ FULL UPDATE (PUT)
    @Override
    public EmployeeDTO updateFully(Long id, EmployeeDTO dto) {

        Employee existing = employeeInterface.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

        // Full overwrite (putMapper)
        putMapper.map(dto, existing);

        Employee saved = employeeInterface.save(existing);

        return putMapper.map(saved, EmployeeDTO.class);
    }
}
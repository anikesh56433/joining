package com.crud.operation.controller;

import com.crud.operation.dto.EmployeeDTO;
import com.crud.operation.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    // ✅ CREATE
    @PostMapping
    public EmployeeDTO create(@RequestBody @Valid EmployeeDTO dto) {
        return service.create(dto);
    }

    // ✅ GET ALL
    @GetMapping
    public List<EmployeeDTO> getAll() {
        return service.getAll();
    }

    // ✅ GET BY ID (FIXED 🔥)
    @GetMapping("/{id}")
    public EmployeeDTO getById(@PathVariable Long id) {
        return service.getById(id);
    }

    // ✅ FULL UPDATE (PUT)
    @PutMapping("/{id}")
    public EmployeeDTO updateFully(@PathVariable Long id,
                                   @RequestBody @Valid EmployeeDTO dto) {
        return service.updateFully(id, dto);
    }

    // ✅ PARTIAL UPDATE (PATCH)
    @PatchMapping("/{id}")
    public EmployeeDTO updatePartial(@PathVariable Long id,
                                     @RequestBody EmployeeDTO dto) {
        return service.updatePartial(id, dto);
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteById(id);
        return "Employee deleted successfully";
    }
}
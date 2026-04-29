package com.backend.day2.controller;

import com.backend.day2.dto.ApiResponse;
import com.backend.day2.dto.StudentRequestDTO;
import com.backend.day2.dto.StudentResponseDTO;
import com.backend.day2.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PostMapping
    public ResponseEntity<ApiResponse<StudentResponseDTO>> createStudent(@Valid @RequestBody StudentRequestDTO requestDTO) {
        StudentResponseDTO response = studentService.createStudent(requestDTO);
        ApiResponse<StudentResponseDTO> apiResponse = new ApiResponse<>(true, "Student created successfully", response);
        return new ResponseEntity<>(apiResponse, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<StudentResponseDTO>>> getAllStudents(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id,asc") String[] sort) {
        Sort.Direction direction = Sort.Direction.fromString(sort[1]);
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sort[0]));
        Page<StudentResponseDTO> students = studentService.getAllStudents(pageable);
        ApiResponse<Page<StudentResponseDTO>> apiResponse = new ApiResponse<>(true, "Students fetched successfully", students);
        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<StudentResponseDTO>> getStudentById(@PathVariable Long id) {
        StudentResponseDTO response = studentService.getStudentById(id);
        ApiResponse<StudentResponseDTO> apiResponse = new ApiResponse<>(true, "Student fetched successfully", response);
        return ResponseEntity.ok(apiResponse);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<StudentResponseDTO>> updateStudent(@PathVariable Long id, @Valid @RequestBody StudentRequestDTO requestDTO) {
        StudentResponseDTO response = studentService.updateStudent(id, requestDTO);
        ApiResponse<StudentResponseDTO> apiResponse = new ApiResponse<>(true, "Student updated successfully", response);
        return ResponseEntity.ok(apiResponse);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<StudentResponseDTO>> partialUpdateStudent(@PathVariable Long id, @RequestBody StudentRequestDTO requestDTO) {
        StudentResponseDTO response = studentService.partialUpdateStudent(id, requestDTO);
        ApiResponse<StudentResponseDTO> apiResponse = new ApiResponse<>(true, "Student partially updated successfully", response);
        return ResponseEntity.ok(apiResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        ApiResponse<Void> apiResponse = new ApiResponse<>(true, "Student deleted successfully", null);
        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<Page<StudentResponseDTO>>> searchStudents(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id,asc") String[] sort) {
        Sort.Direction direction = Sort.Direction.fromString(sort[1]);
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sort[0]));
        Page<StudentResponseDTO> students = studentService.searchStudents(keyword, pageable);
        ApiResponse<Page<StudentResponseDTO>> apiResponse = new ApiResponse<>(true, "Students searched successfully", students);
        return ResponseEntity.ok(apiResponse);
    }
}

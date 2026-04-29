package com.backend.day2.service;

import com.backend.day2.dto.StudentRequestDTO;
import com.backend.day2.dto.StudentResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface StudentService {

    StudentResponseDTO createStudent(StudentRequestDTO requestDTO);

    Page<StudentResponseDTO> getAllStudents(Pageable pageable);

    StudentResponseDTO getStudentById(Long id);

    StudentResponseDTO updateStudent(Long id, StudentRequestDTO requestDTO);

    StudentResponseDTO partialUpdateStudent(Long id, StudentRequestDTO requestDTO);

    void deleteStudent(Long id);

    Page<StudentResponseDTO> searchStudents(String keyword, Pageable pageable);
}

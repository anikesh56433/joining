package com.backend.day2.service;

import com.backend.day2.dto.StudentRequestDTO;
import com.backend.day2.dto.StudentResponseDTO;
import com.backend.day2.entity.Student;
import com.backend.day2.exception.ResourceNotFoundException;
import com.backend.day2.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public StudentResponseDTO createStudent(StudentRequestDTO requestDTO) {
        log.info("Creating student with email: {}", requestDTO.getEmail());

        if (studentRepository.findByEmail(requestDTO.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        Student student = modelMapper.map(requestDTO, Student.class);
        Student savedStudent = studentRepository.save(student);
        log.info("Student created with id: {}", savedStudent.getId());

        return modelMapper.map(savedStudent, StudentResponseDTO.class);
    }

    @Override
    public Page<StudentResponseDTO> getAllStudents(Pageable pageable) {
        log.info("Fetching all students with pagination");
        Page<Student> students = studentRepository.findAll(pageable);
        return students.map(student -> modelMapper.map(student, StudentResponseDTO.class));
    }

    @Override
    public StudentResponseDTO getStudentById(Long id) {
        log.info("Fetching student by id: {}", id);
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
        return modelMapper.map(student, StudentResponseDTO.class);
    }

    @Override
    @Transactional
    public StudentResponseDTO updateStudent(Long id, StudentRequestDTO requestDTO) {
        log.info("Updating student with id: {}", id);
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));

        if (!student.getEmail().equals(requestDTO.getEmail()) &&
            studentRepository.findByEmail(requestDTO.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        modelMapper.map(requestDTO, student);
        Student updatedStudent = studentRepository.save(student);
        log.info("Student updated with id: {}", updatedStudent.getId());

        return modelMapper.map(updatedStudent, StudentResponseDTO.class);
    }

    @Override
    @Transactional
    public StudentResponseDTO partialUpdateStudent(Long id, StudentRequestDTO requestDTO) {
        log.info("Partially updating student with id: {}", id);
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));

        if (requestDTO.getFirstName() != null) student.setFirstName(requestDTO.getFirstName());
        if (requestDTO.getLastName() != null) student.setLastName(requestDTO.getLastName());
        if (requestDTO.getEmail() != null) {
            if (!student.getEmail().equals(requestDTO.getEmail()) &&
                studentRepository.findByEmail(requestDTO.getEmail()).isPresent()) {
                throw new RuntimeException("Email already exists");
            }
            student.setEmail(requestDTO.getEmail());
        }
        if (requestDTO.getPhoneNumber() != null) student.setPhoneNumber(requestDTO.getPhoneNumber());
        if (requestDTO.getCourse() != null) student.setCourse(requestDTO.getCourse());

        Student updatedStudent = studentRepository.save(student);
        log.info("Student partially updated with id: {}", updatedStudent.getId());

        return modelMapper.map(updatedStudent, StudentResponseDTO.class);
    }

    @Override
    @Transactional
    public void deleteStudent(Long id) {
        log.info("Deleting student with id: {}", id);
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
        studentRepository.delete(student);
        log.info("Student deleted with id: {}", id);
    }

    @Override
    public Page<StudentResponseDTO> searchStudents(String keyword, Pageable pageable) {
        log.info("Searching students with keyword: {}", keyword);
        Page<Student> students = studentRepository.searchStudents(keyword, pageable);
        return students.map(student -> modelMapper.map(student, StudentResponseDTO.class));
    }
}

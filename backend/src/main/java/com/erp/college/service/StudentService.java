package com.erp.college.service;

import com.erp.college.dto.StudentDTOs.StudentCreateRequest;
import com.erp.college.dto.StudentDTOs.StudentResponse;
import com.erp.college.dto.StudentDTOs.StudentUpdateRequest;
import com.erp.college.entity.Department;
import com.erp.college.entity.Role;
import com.erp.college.entity.Student;
import com.erp.college.entity.User;
import com.erp.college.exception.DuplicateResourceException;
import com.erp.college.exception.ResourceNotFoundException;
import com.erp.college.repository.DepartmentRepository;
import com.erp.college.repository.StudentRepository;
import com.erp.college.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final UserRepository userRepository;
    private final DepartmentRepository departmentRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public StudentResponse create(StudentCreateRequest req) {
        if (userRepository.existsByEmail(req.email())) {
            throw new DuplicateResourceException("Email already registered: " + req.email());
        }
        if (studentRepository.existsByRollNumber(req.rollNumber())) {
            throw new DuplicateResourceException("Roll number already exists: " + req.rollNumber());
        }

        User user = User.builder()
            .fullName(req.fullName())
            .email(req.email())
            .password(passwordEncoder.encode(req.password()))
            .role(Role.STUDENT)
            .build();
        userRepository.save(user);

        Department department = null;
        if (req.departmentId() != null) {
            department = departmentRepository.findById(req.departmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found: " + req.departmentId()));
        }

        Student student = Student.builder()
            .user(user)
            .rollNumber(req.rollNumber())
            .department(department)
            .branch(req.branch())
            .semester(req.semester())
            .admissionYear(req.admissionYear())
            .phone(req.phone())
            .address(req.address())
            .build();

        return toResponse(studentRepository.save(student));
    }

    public Page<StudentResponse> list(Pageable pageable) {
        return studentRepository.findAll(pageable).map(this::toResponse);
    }

    public StudentResponse getById(Long id) {
        return toResponse(findOrThrow(id));
    }

    @Transactional
    public StudentResponse update(Long id, StudentUpdateRequest req) {
        Student student = findOrThrow(id);

        if (req.fullName() != null) student.getUser().setFullName(req.fullName());
        if (req.branch() != null) student.setBranch(req.branch());
        if (req.semester() != null) student.setSemester(req.semester());
        if (req.phone() != null) student.setPhone(req.phone());
        if (req.address() != null) student.setAddress(req.address());
        if (req.departmentId() != null) {
            Department department = departmentRepository.findById(req.departmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found: " + req.departmentId()));
            student.setDepartment(department);
        }

        return toResponse(studentRepository.save(student));
    }

    @Transactional
    public void delete(Long id) {
        Student student = findOrThrow(id);
        studentRepository.delete(student);
        userRepository.delete(student.getUser());
    }

    private Student findOrThrow(Long id) {
        return studentRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Student not found: " + id));
    }

    private StudentResponse toResponse(Student s) {
        return new StudentResponse(
            s.getId(),
            s.getUser().getFullName(),
            s.getUser().getEmail(),
            s.getRollNumber(),
            s.getDepartment() != null ? s.getDepartment().getName() : null,
            s.getBranch(),
            s.getSemester(),
            s.getAdmissionYear(),
            s.getPhone(),
            s.getAddress()
        );
    }
}

package com.erp.college.service;

import com.erp.college.dto.FacultyDTOs.FacultyCreateRequest;
import com.erp.college.dto.FacultyDTOs.FacultyResponse;
import com.erp.college.dto.FacultyDTOs.FacultyUpdateRequest;
import com.erp.college.entity.Department;
import com.erp.college.entity.Faculty;
import com.erp.college.entity.Role;
import com.erp.college.entity.User;
import com.erp.college.exception.DuplicateResourceException;
import com.erp.college.exception.ResourceNotFoundException;
import com.erp.college.repository.DepartmentRepository;
import com.erp.college.repository.FacultyRepository;
import com.erp.college.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FacultyService {

    private final FacultyRepository facultyRepository;
    private final UserRepository userRepository;
    private final DepartmentRepository departmentRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public FacultyResponse create(FacultyCreateRequest req) {
        if (userRepository.existsByEmail(req.email())) {
            throw new DuplicateResourceException("Email already registered: " + req.email());
        }
        if (facultyRepository.existsByEmployeeId(req.employeeId())) {
            throw new DuplicateResourceException("Employee ID already exists: " + req.employeeId());
        }

        User user = User.builder()
            .fullName(req.fullName())
            .email(req.email())
            .password(passwordEncoder.encode(req.password()))
            .role(Role.FACULTY)
            .build();
        userRepository.save(user);

        Department department = null;
        if (req.departmentId() != null) {
            department = departmentRepository.findById(req.departmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found: " + req.departmentId()));
        }

        Faculty faculty = Faculty.builder()
            .user(user)
            .employeeId(req.employeeId())
            .department(department)
            .designation(req.designation())
            .qualification(req.qualification())
            .phone(req.phone())
            .build();

        return toResponse(facultyRepository.save(faculty));
    }

    public List<FacultyResponse> list() {
        return facultyRepository.findAll().stream().map(this::toResponse).toList();
    }

    public FacultyResponse getById(Long id) {
        return toResponse(findOrThrow(id));
    }

    @Transactional
    public FacultyResponse update(Long id, FacultyUpdateRequest req) {
        Faculty faculty = findOrThrow(id);

        if (req.fullName() != null) faculty.getUser().setFullName(req.fullName());
        if (req.designation() != null) faculty.setDesignation(req.designation());
        if (req.qualification() != null) faculty.setQualification(req.qualification());
        if (req.phone() != null) faculty.setPhone(req.phone());
        if (req.departmentId() != null) {
            Department department = departmentRepository.findById(req.departmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found: " + req.departmentId()));
            faculty.setDepartment(department);
        }

        return toResponse(facultyRepository.save(faculty));
    }

    @Transactional
    public void delete(Long id) {
        Faculty faculty = findOrThrow(id);
        facultyRepository.delete(faculty);
        userRepository.delete(faculty.getUser());
    }

    private Faculty findOrThrow(Long id) {
        return facultyRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Faculty not found: " + id));
    }

    private FacultyResponse toResponse(Faculty f) {
        return new FacultyResponse(
            f.getId(),
            f.getUser().getFullName(),
            f.getUser().getEmail(),
            f.getEmployeeId(),
            f.getDepartment() != null ? f.getDepartment().getName() : null,
            f.getDesignation(),
            f.getQualification(),
            f.getPhone()
        );
    }
}

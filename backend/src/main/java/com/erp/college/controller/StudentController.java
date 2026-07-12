package com.erp.college.controller;

import com.erp.college.dto.ApiResponse;
import com.erp.college.dto.StudentDTOs.StudentResponse;
import com.erp.college.repository.StudentRepository;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.erp.college.security.CustomUserDetails;
import com.erp.college.exception.ResourceNotFoundException;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
@Tag(name = "Student", description = "Student self-service endpoints")
public class StudentController {

    private final StudentRepository studentRepository;

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<StudentResponse>> getMyProfile(
            @AuthenticationPrincipal CustomUserDetails principal) {

        var student = studentRepository.findByUserEmail(principal.getUsername())
            .orElseThrow(() -> new ResourceNotFoundException("Student profile not found"));

        StudentResponse response = new StudentResponse(
            student.getId(),
            student.getUser().getFullName(),
            student.getUser().getEmail(),
            student.getRollNumber(),
            student.getDepartment() != null ? student.getDepartment().getName() : null,
            student.getBranch(),
            student.getSemester(),
            student.getAdmissionYear(),
            student.getPhone(),
            student.getAddress()
        );

        return ResponseEntity.ok(ApiResponse.ok("Profile fetched", response));
    }
}

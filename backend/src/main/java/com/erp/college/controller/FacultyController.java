package com.erp.college.controller;

import com.erp.college.dto.ApiResponse;
import com.erp.college.dto.FacultyDTOs.FacultyResponse;
import com.erp.college.exception.ResourceNotFoundException;
import com.erp.college.repository.FacultyRepository;
import com.erp.college.security.CustomUserDetails;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/faculty")
@RequiredArgsConstructor
@Tag(name = "Faculty", description = "Faculty self-service endpoints")
public class FacultyController {

    private final FacultyRepository facultyRepository;

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<FacultyResponse>> getMyProfile(
            @AuthenticationPrincipal CustomUserDetails principal) {

        var faculty = facultyRepository.findByUserEmail(principal.getUsername())
            .orElseThrow(() -> new ResourceNotFoundException("Faculty profile not found"));

        FacultyResponse response = new FacultyResponse(
            faculty.getId(),
            faculty.getUser().getFullName(),
            faculty.getUser().getEmail(),
            faculty.getEmployeeId(),
            faculty.getDepartment() != null ? faculty.getDepartment().getName() : null,
            faculty.getDesignation(),
            faculty.getQualification(),
            faculty.getPhone()
        );

        return ResponseEntity.ok(ApiResponse.ok("Profile fetched", response));
    }
}

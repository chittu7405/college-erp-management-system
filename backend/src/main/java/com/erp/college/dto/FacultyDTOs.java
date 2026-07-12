package com.erp.college.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class FacultyDTOs {

    public record FacultyCreateRequest(
        @NotBlank String fullName,
        @Email @NotBlank String email,
        @NotBlank @Size(min = 8) String password,
        @NotBlank String employeeId,
        Long departmentId,
        String designation,
        String qualification,
        String phone
    ) {}

    public record FacultyUpdateRequest(
        String fullName,
        Long departmentId,
        String designation,
        String qualification,
        String phone
    ) {}

    public record FacultyResponse(
        Long id,
        String fullName,
        String email,
        String employeeId,
        String departmentName,
        String designation,
        String qualification,
        String phone
    ) {}
}

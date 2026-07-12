package com.erp.college.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class StudentDTOs {

    public record StudentCreateRequest(
        @NotBlank String fullName,
        @Email @NotBlank String email,
        @NotBlank @Size(min = 8) String password,
        @NotBlank String rollNumber,
        Long departmentId,
        String branch,
        Integer semester,
        Integer admissionYear,
        String phone,
        String address
    ) {}

    public record StudentUpdateRequest(
        String fullName,
        Long departmentId,
        String branch,
        Integer semester,
        String phone,
        String address
    ) {}

    public record StudentResponse(
        Long id,
        String fullName,
        String email,
        String rollNumber,
        String departmentName,
        String branch,
        Integer semester,
        Integer admissionYear,
        String phone,
        String address
    ) {}
}

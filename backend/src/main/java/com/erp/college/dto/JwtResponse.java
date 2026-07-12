package com.erp.college.dto;

import com.erp.college.entity.Role;

public record JwtResponse(
    String accessToken,
    String refreshToken,
    String tokenType,
    Long userId,
    String email,
    Role role
) {}

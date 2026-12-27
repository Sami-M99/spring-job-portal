package com.sami.jobportal_demo.auth.dto;

public record LoginResponseDto(
        String message,
        UserDto user,
        String jwtToken
) {
}


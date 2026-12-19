package com.sami.jobportal_demo.auth.dto;

public record LoginRequestDto(
        String username,
        String password
) {
}

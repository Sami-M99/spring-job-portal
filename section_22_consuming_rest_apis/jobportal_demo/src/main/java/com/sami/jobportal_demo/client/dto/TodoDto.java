package com.sami.jobportal_demo.client.dto;

public record TodoDto(Long userId, Long id, String title, boolean completed) {
}

package com.alura.forumhub.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class TopicoRequestDto {
    @NotBlank
    private String title;
    @NotBlank
    private String message;
    @NotNull
    private Long courseId;

    public TopicoRequestDto() {}
    public TopicoRequestDto(String title, String message, Long courseId) {
        this.title = title; this.message = message; this.courseId = courseId;
    }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public Long getCourseId() { return courseId; }
    public void setCourseId(Long courseId) { this.courseId = courseId; }
}
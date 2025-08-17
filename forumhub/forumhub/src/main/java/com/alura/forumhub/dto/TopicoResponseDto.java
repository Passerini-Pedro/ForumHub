package com.alura.forumhub.dto;

import java.time.LocalDateTime;

public class TopicoResponseDto {
    private Long id;
    private String title;
    private String message;
    private String courseName;
    private String authorName;
    private LocalDateTime createdAt;

    public TopicoResponseDto() {}
    public TopicoResponseDto(Long id, String title, String message, String courseName, String authorName, LocalDateTime createdAt) {
        this.id = id; this.title = title; this.message = message; this.courseName = courseName; this.authorName = authorName; this.createdAt = createdAt;
    }
    // getters/setters...
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }
    public String getAuthorName() { return authorName; }
    public void setAuthorName(String authorName) { this.authorName = authorName; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
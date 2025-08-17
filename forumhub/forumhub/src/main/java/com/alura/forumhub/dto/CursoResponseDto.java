package com.alura.forumhub.dto;

import java.time.LocalDateTime;

public class CursoResponseDto {

    private Long id;
    private String name;
    private String category;
    private LocalDateTime createdAt;

    public CursoResponseDto() {}

    public CursoResponseDto(Long id, String name, String category, LocalDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
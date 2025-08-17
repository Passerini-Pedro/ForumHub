package com.alura.forumhub.dto;

import jakarta.validation.constraints.NotBlank;

public class CursoRequestDto {

    @NotBlank(message = "Nome do curso é obrigatório")
    private String name;

    @NotBlank(message = "Categoria é obrigatória")
    private String category;

    public CursoRequestDto() {}

    public CursoRequestDto(String name, String category) {
        this.name = name;
        this.category = category;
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
}
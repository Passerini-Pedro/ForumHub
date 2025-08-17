package com.alura.forumhub.dto;

import jakarta.validation.constraints.NotBlank;

public class TopicoUpdateDto {
    @NotBlank
    private String title;
    @NotBlank
    private String message;

    public TopicoUpdateDto() {}
    public TopicoUpdateDto(String title, String message) { this.title = title; this.message = message; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
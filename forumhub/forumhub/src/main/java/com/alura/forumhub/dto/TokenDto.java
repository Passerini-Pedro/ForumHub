package com.alura.forumhub.dto;

public class TokenDto {
    private String token;
    private String type = "Bearer";
    public TokenDto() {}
    public TokenDto(String token) { this.token = token; }
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
}
package com.minigfg.auth.auth_service.dto;

public class UserDTO {
    private String email;
    private String fullName;

    public UserDTO(String email, String fullName) {
        this.email = email;
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getFullName() {
        return fullName;
    }
}

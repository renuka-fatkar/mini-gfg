package com.minigfg.auth.auth_service.dto;
// DTOs inside controller file (or move to separate files)
    public class RegisterRequest {
        private String email;
        private String fullName;
        private String password;
        // getters + setters
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getFullName() { return fullName; }
        public void setFullName(String fullName) { this.fullName = fullName; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }
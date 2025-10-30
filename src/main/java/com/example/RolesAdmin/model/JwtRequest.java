package com.example.RolesAdmin.model;

public class JwtRequest {
    private String email;
    private String password;

    // 🔹 No-args constructor
    public JwtRequest() {
    }

    // 🔹 All-args constructor
    public JwtRequest(String email, String password) {
        this.email = email;
        this.password = password;
    }

    // 🔹 Getters
    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    // 🔹 Setters
    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // 🔹 toString
    @Override
    public String toString() {
        return "JwtRequest{" +
                "email='" + email + '\'' +
                ", password='" + password + '\'' +
                '}';
    }

    // 🔹 Builder pattern
    public static class Builder {
        private String email;
        private String password;

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder password(String password) {
            this.password = password;
            return this;
        }

        public JwtRequest build() {
            return new JwtRequest(email, password);
        }
    }

    // static method to get builder instance
    public static Builder builder() {
        return new Builder();
    }
}

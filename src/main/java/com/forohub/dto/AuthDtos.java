package com.forohub.dto;

import jakarta.validation.constraints.NotBlank;

public class AuthDtos {

    public static class RegisterRequest {
        @NotBlank(message = "El usuario es obligatorio")
        public String username;

        @NotBlank(message = "La contraseña es obligatoria")
        public String password;
    }

    public static class LoginRequest {
        @NotBlank(message = "El usuario es obligatorio")
        public String username;

        @NotBlank(message = "La contraseña es obligatoria")
        public String password;
    }

    public static class AuthResponse {
        public String token;
        public AuthResponse(String token) { this.token = token; }
    }
}

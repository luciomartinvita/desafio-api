package com.alura.forum.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record RegisterRequest(
    @NotBlank String nombre,
    @NotBlank @Email String email,
    @NotBlank String password
) {}

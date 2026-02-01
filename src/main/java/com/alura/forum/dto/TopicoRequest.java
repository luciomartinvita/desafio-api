package com.alura.forum.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record TopicoRequest(
    @NotBlank String titulo,
    @NotBlank String mensaje,
    @NotBlank String curso,
    @NotNull Long usuarioId
) {}

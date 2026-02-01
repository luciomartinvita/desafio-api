package com.alura.forum.dto;

import com.alura.forum.model.EstadoTopico;
import com.alura.forum.model.Topico;

import java.time.LocalDateTime;

public record TopicoResponse(
    Long id,
    String titulo,
    String mensaje,
    String curso,
    Long usuarioId,
    String nombreUsuario,
    LocalDateTime fechaCreacion,
    EstadoTopico estado
) {
    public TopicoResponse(Topico topico) {
        this(
            topico.getId(),
            topico.getTitulo(),
            topico.getMensaje(),
            topico.getCurso(),
            topico.getAutor().getId(),
            topico.getAutor().getNombre(),
            topico.getFechaCreacion(),
            topico.getEstado()
        );
    }
}

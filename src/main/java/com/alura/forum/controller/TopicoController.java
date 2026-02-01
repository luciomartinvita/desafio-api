package com.alura.forum.controller;

import com.alura.forum.dto.TopicoRequest;
import com.alura.forum.dto.TopicoResponse;
import com.alura.forum.service.TopicoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

// Controlador para manejar los tópicos del foro
// Acá es donde pasa toda la magia de las preguntas y respuestas
@RestController
@RequestMapping("/topicos")
// Este es el controlador de tópicos, donde se manejan todas las peticiones HTTP.
// ¡A ver si funciona todo bien!
public class TopicoController {

    @Autowired
    private TopicoService service;

    @GetMapping
    public ResponseEntity<List<TopicoResponse>> listar() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TopicoResponse> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(service.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<TopicoResponse> crear(@RequestBody @Valid TopicoRequest data, UriComponentsBuilder uriBuilder) {
        var response = service.crear(data);
        var uri = uriBuilder.path("/topicos/{id}").buildAndExpand(response.id()).toUri();
        return ResponseEntity.created(uri).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TopicoResponse> actualizar(@PathVariable Long id, @RequestBody @Valid TopicoRequest data) {
        return ResponseEntity.ok(service.actualizar(id, data));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.ok().build();
    }
}

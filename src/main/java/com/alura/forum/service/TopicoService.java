package com.alura.forum.service;

import com.alura.forum.dto.TopicoRequest;
import com.alura.forum.dto.TopicoResponse;
import com.alura.forum.model.Topico;
import com.alura.forum.repository.TopicoRepository;
import com.alura.forum.repository.UsuarioRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TopicoService {

    @Autowired
    private TopicoRepository repository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<TopicoResponse> listarTodos() {
        return repository.findAll().stream()
                .map(TopicoResponse::new)
                .collect(Collectors.toList());
    }

    public TopicoResponse obtenerPorId(Long id) {
        var topico = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tópico no encontrado"));
        return new TopicoResponse(topico);
    }

    @Transactional
    public TopicoResponse crear(TopicoRequest data) {
        var autor = usuarioRepository.findById(data.usuarioId())
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado"));

        var topico = new Topico(data.titulo(), data.mensaje(), autor, data.curso());
        repository.save(topico);
        return new TopicoResponse(topico);
    }

    @Transactional
    public TopicoResponse actualizar(Long id, TopicoRequest data) {
        var topico = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tópico no encontrado"));

        topico.setTitulo(data.titulo());
        topico.setMensaje(data.mensaje());
        topico.setCurso(data.curso());

        return new TopicoResponse(topico);
    }

    @Transactional
    public void eliminar(Long id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Tópico no encontrado");
        }
        repository.deleteById(id);
    }
}

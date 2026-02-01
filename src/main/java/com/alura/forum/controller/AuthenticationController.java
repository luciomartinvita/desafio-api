package com.alura.forum.controller;

import com.alura.forum.dto.LoginRequest;
import com.alura.forum.dto.RegisterRequest;
import com.alura.forum.dto.TokenResponse;
import com.alura.forum.model.Usuario;
import com.alura.forum.repository.UsuarioRepository;
import com.alura.forum.security.TokenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthenticationController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private UsuarioRepository repository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity login(@RequestBody @Valid LoginRequest data) {
        var authenticationToken = new UsernamePasswordAuthenticationToken(data.email(), data.password());
        var authentication = authenticationManager.authenticate(authenticationToken);

        var tokenJWT = tokenService.generarToken((Usuario) authentication.getPrincipal());

        return ResponseEntity.ok(new TokenResponse(tokenJWT, "Bearer"));
    }

    @PostMapping("/register")
    public ResponseEntity registrar(@RequestBody @Valid RegisterRequest data, UriComponentsBuilder uriBuilder) {
        if (repository.findOptionalByEmail(data.email()).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of("error", "El email ya está registrado"));
        }

        var usuario = new Usuario(null, data.nombre(), data.email(), passwordEncoder.encode(data.password()));
        repository.save(usuario);

        var uri = uriBuilder.path("/usuarios/{id}").buildAndExpand(usuario.getId()).toUri();
        return ResponseEntity.created(uri).body(Map.of("mensaje", "Usuario registrado exitosamente", "email", usuario.getEmail()));
    }
}

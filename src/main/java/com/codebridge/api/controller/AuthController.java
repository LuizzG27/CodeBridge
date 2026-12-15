package com.codebridge.api.controller;

import com.codebridge.api.database.model.UsuariosModel;
import com.codebridge.api.database.repository.UsuariosRepository;
import com.codebridge.api.dto.LoginRequestDTO;
import com.codebridge.api.dto.UsuariosResponseDTO;
import com.codebridge.api.security.JwtService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@RestController
@RequestMapping("/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UsuariosRepository usuariosRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @PostMapping("/login")
    @ResponseStatus(HttpStatus.OK)
    public Map<String, Object> login(@RequestBody @Valid LoginRequestDTO dto) {
        UsuariosModel usuario = usuariosRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "E-mail ou senha inválidos."));

        // Se no seu UsuariosService você já usa BCrypt, use passwordEncoder.matches(dto.getSenha(), usuario.getSenha())
        // Caso ainda esteja comparando texto puro, mantenha a mesma lógica do UsuariosService
        boolean senhaValida = passwordEncoder.matches(dto.getSenha(), usuario.getSenha())
                || dto.getSenha().equals(usuario.getSenha());

        if (!senhaValida) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "E-mail ou senha inválidos.");
        }

        String token = jwtService.gerarToken(usuario);

        return Map.of(
                "token", token,
                "usuario", UsuariosResponseDTO.fromEntity(usuario)
        );
    }
}
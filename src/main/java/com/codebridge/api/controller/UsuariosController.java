package com.codebridge.api.controller;

import com.codebridge.api.dto.UsuariosRequestDTO;
import com.codebridge.api.dto.UsuariosResponseDTO;
import com.codebridge.api.service.UsuariosService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/usuarios")
@RequiredArgsConstructor
public class UsuariosController {

    private final UsuariosService usuariosService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UsuariosResponseDTO createUsuario(@RequestBody @Valid UsuariosRequestDTO dto) {
        return usuariosService.createUsuario(dto);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<UsuariosResponseDTO> findAll() {
        return usuariosService.findAll();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public UsuariosResponseDTO findById(@PathVariable Integer id) {
        return usuariosService.findById(id);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public UsuariosResponseDTO updateUsuario(@PathVariable Integer id,
                                             @RequestBody @Valid UsuariosRequestDTO dto) {
        return usuariosService.updateUsuario(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteUsuario(@PathVariable Integer id) {
        usuariosService.deleteUsuario(id);
    }
}
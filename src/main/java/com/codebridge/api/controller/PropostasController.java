package com.codebridge.api.controller;

import com.codebridge.api.dto.PropostasRequestDTO;
import com.codebridge.api.dto.PropostasResponseDTO;
import com.codebridge.api.service.PropostasService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/propostas")
@RequiredArgsConstructor
public class PropostasController {

    private final PropostasService propostasService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PropostasResponseDTO enviarProposta(@RequestBody @Valid PropostasRequestDTO dto) {
        return propostasService.enviarProposta(dto);
    }

    @GetMapping("/projeto/{projetoId}")
    @ResponseStatus(HttpStatus.OK)
    public List<PropostasResponseDTO> listarPorProjeto(@PathVariable Integer projetoId) {
        return propostasService.listarPorProjeto(projetoId);
    }

    @GetMapping("/freelancer/{freelancerId}")
    @ResponseStatus(HttpStatus.OK)
    public List<PropostasResponseDTO> listarPorFreelancer(@PathVariable Integer freelancerId) {
        return propostasService.listarPorFreelancer(freelancerId);
    }

    @PatchMapping("/{id}/aceitar")
    @ResponseStatus(HttpStatus.OK)
    public PropostasResponseDTO aceitarProposta(@PathVariable Integer id,
                                                @RequestParam Integer clienteId) {
        return propostasService.aceitarProposta(id, clienteId);
    }

    @PatchMapping("/{id}/recusar")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void recusarProposta(@PathVariable Integer id,
                                @RequestParam Integer clienteId) {
        propostasService.recusarProposta(id, clienteId);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluirProposta(@PathVariable Integer id) {
        propostasService.excluirProposta(id);
    }
}
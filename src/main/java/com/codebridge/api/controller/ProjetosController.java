package com.codebridge.api.controller;

import com.codebridge.api.database.model.ProjetosModel;
import com.codebridge.api.dto.ProjetosDTO;
import com.codebridge.api.service.ProjetosService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/projetos")
@RequiredArgsConstructor
public class ProjetosController {

    private final ProjetosService projetosService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ProjetosModel> findAll() {
        return projetosService.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProjetosModel createProjeto(@RequestBody @Valid ProjetosDTO projetosDTO) {
        return projetosService.createProjeto(projetosDTO);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ProjetosModel updateProjeto(@PathVariable Integer id,
                                       @RequestBody @Valid ProjetosDTO projetosDTO) {
        return projetosService.atualizarProjeto(projetosDTO, id);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ProjetosModel findById(@PathVariable Integer id) {
        return projetosService.findById(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProjeto(@PathVariable Integer id) {
        projetosService.deleteProjeto(id);
    }
    @PatchMapping("/{id}/concluir")
    @ResponseStatus(HttpStatus.OK)
    public ProjetosModel concluirProjeto(@PathVariable Integer id,
                                         @RequestParam Integer clienteId) {
        return projetosService.concluirProjeto(id, clienteId);
    }
}
package com.codebridge.api.service;

import com.codebridge.api.exception.NotFoundException;
import com.codebridge.api.database.model.ProjetosModel;
import com.codebridge.api.dto.ProjetosDTO;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProjetosService {
    private static final List<ProjetosModel> PROJETOS = new ArrayList<>();

    static {
        PROJETOS.add(ProjetosModel.builder()
                .id(1)
                .nome("Site de Pet")
                .valor(new BigDecimal(2500))
                .descricao("Um site para adoção de pets")
                .prazo(30)
                .build());

        PROJETOS.add(ProjetosModel.builder()
                .id(2)
                .nome("Site de Imóveis")
                .valor(new BigDecimal(2500))
                .descricao("Um site para aluguel de casas e apartamentos")
                .prazo(20)
                .build());
    }

    public List<ProjetosModel> findAll() {
        return new ArrayList<>(PROJETOS);
    }

    public ProjetosModel findById(Integer id) {
        return PROJETOS.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Projeto não encontrado!"));
    }

    public ProjetosModel createProjeto(ProjetosDTO projetosDTO) {
        Integer identificador = PROJETOS.stream()
                .mapToInt(ProjetosModel::getId)
                .max()
                .orElse(0) + 1;

        ProjetosModel novoProjeto = ProjetosModel.builder()
                .id(identificador)
                .nome(projetosDTO.getNome())
                .valor(projetosDTO.getValor())
                .prazo(projetosDTO.getPrazo())
                .descricao(projetosDTO.getDescricao())
                .build();

        PROJETOS.add(novoProjeto);

        return novoProjeto;
    }

    public ProjetosModel atualizarProjeto(ProjetosDTO projetosDTO, Integer id) {
        ProjetosModel projeto = findById(id);

        projeto.setNome(projetosDTO.getNome());
        projeto.setValor(projetosDTO.getValor());
        projeto.setPrazo(projetosDTO.getPrazo());
        projeto.setDescricao(projetosDTO.getDescricao());

        return projeto;
    }

    public void deleteProjeto(Integer id) {
        ProjetosModel projeto = findById(id);
        PROJETOS.remove(projeto);
    }
}
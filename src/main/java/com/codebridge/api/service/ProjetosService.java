package com.codebridge.api.service;

import com.codebridge.api.database.model.ProjetosModel;
import com.codebridge.api.database.model.UsuariosModel;
import com.codebridge.api.database.model.enums.StatusProjeto;
import com.codebridge.api.database.model.enums.TipoUsuario;
import com.codebridge.api.database.repository.ProjetosRepository;
import com.codebridge.api.database.repository.UsuariosRepository;
import com.codebridge.api.dto.ProjetosDTO;
import com.codebridge.api.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjetosService {

    private final ProjetosRepository projetosRepository;
    private final UsuariosRepository usuariosRepository;

    public List<ProjetosModel> findAll() {
        return projetosRepository.findAll();
    }

    public ProjetosModel findById(Integer id) {
        return projetosRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Projeto não encontrado!"));
    }

    public ProjetosModel createProjeto(ProjetosDTO projetosDTO) {
        UsuariosModel cliente = usuariosRepository.findById(projetosDTO.getClienteId())
                .orElseThrow(() -> new NotFoundException("Cliente não encontrado!"));

        if (cliente.getTipo() != TipoUsuario.CLIENTE) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Apenas usuários do tipo CLIENTE podem cadastrar projetos.");
        }

        ProjetosModel novoProjeto = ProjetosModel.builder()
                .nome(projetosDTO.getNome())
                .valor(projetosDTO.getValor())
                .prazo(projetosDTO.getPrazo())
                .descricao(projetosDTO.getDescricao())
                .status(StatusProjeto.ABERTO)
                .cliente(cliente)
                .build();

        return projetosRepository.save(novoProjeto);
    }

    public ProjetosModel atualizarProjeto(ProjetosDTO projetosDTO, Integer id) {
        ProjetosModel projeto = findById(id);

        projeto.setNome(projetosDTO.getNome());
        projeto.setValor(projetosDTO.getValor());
        projeto.setPrazo(projetosDTO.getPrazo());
        projeto.setDescricao(projetosDTO.getDescricao());

        return projetosRepository.save(projeto);
    }

    public void deleteProjeto(Integer id) {
        ProjetosModel projeto = findById(id);
        projetosRepository.delete(projeto);
    }
    @Transactional
    public ProjetosModel concluirProjeto(Integer projetoId, Integer clienteId) {
        ProjetosModel projeto = projetosRepository.findById(projetoId)
                .orElseThrow(() -> new NotFoundException("Projeto não encontrado!"));

        if (!projeto.getCliente().getId().equals(clienteId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Apenas o cliente dono do projeto pode marcar como entregue.");
        }

        if (projeto.getStatus() != StatusProjeto.EM_ANDAMENTO) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Apenas projetos em andamento podem ser marcados como concluídos.");
        }

        projeto.setStatus(StatusProjeto.CONCLUIDO);
        return projetosRepository.save(projeto);
    }
}